package client.utils;

import commons.Collection;
import commons.EmbedFile;
import commons.Note;
import jakarta.ws.rs.NotFoundException;
import org.commonmark.node.Node;
import org.commonmark.parser.Parser;
import org.commonmark.renderer.html.HtmlRenderer;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MarkdownUtils {

    public static String renderHtml(String markdown, ServerUtils server, Note note, Collection collection) {
        Parser parser = Parser.builder().build();
        Node document = parser.parse(markdown);
        HtmlRenderer renderer = HtmlRenderer.builder().escapeHtml(true).build();
        String htmlText = renderer.render(document);
        return convertMarkdown(htmlText,server, note, collection);
    }

    /**
     * the function takes a ready html and add buttons and links to it,
     * and embeds any images.
     * @param htmlContent previues html
     * @param server server to cheak if the note exist
     * @param note the selected note
     * @param collection the collection of the selected note
     * @return new html with ther relvent changes
     */
    public static String convertMarkdown(String htmlContent,ServerUtils server, Note note, Collection collection) {
        //written by chatGPT mainly with minimal changes
        // Step 1: Convert #word to a styled <span>
        String wordRegex = "#(\\w+)";
        Pattern wordPattern = Pattern.compile(wordRegex);
        Matcher wordMatcher = wordPattern.matcher(htmlContent);

        StringBuffer updatedContent = new StringBuffer();

        while (wordMatcher.find()) {
            String word = wordMatcher.group(1);
            String replacement = "<span style=\"display: inline-block; padding: 5px 10px; border-radius: 10px; " +
                    "background: linear-gradient(to bottom, #f0f0f0, #d0d0d0); border: 1px solid #999; " +
                    "font-size: 14px; font-family: Arial, sans-serif; color: #333; text-align: center; " +
                    "box-shadow: inset 0 1px 2px rgba(0, 0, 0, 0.1);\"onclick=\"handleTagClick('"
                    + word + "')\">" + word + "</span>";
            wordMatcher.appendReplacement(updatedContent, replacement);
        }
        wordMatcher.appendTail(updatedContent);

        // Step 2: Convert [[words ... words]] to a styled <a> (link)
        String linkRegex = "\\[\\[(.+?)\\]\\]";
        Pattern linkPattern = Pattern.compile(linkRegex);
        Matcher linkMatcher = linkPattern.matcher(updatedContent.toString());

        StringBuffer linkContent = new StringBuffer();

        while (linkMatcher.find()) {
            String linkText = linkMatcher.group(1);
            try {
                if (server.hasNote(linkText)) {
                    String replacement = "<a href=\"#\" style=\"text-decoration: none;" +
                            " color: blue; font-size: 14px; font-family: Arial, sans-serif; " +
                            "border-bottom: 1px dashed blue;\" onclick=\"handleLinkClick('"
                            + linkText + "')\">" + linkText + "</a>";
                    linkMatcher.appendReplacement(linkContent, replacement);
                }
                else {
                    String replacement = "<a href=\"#\" style=\"text-decoration: " +
                            "none; color: Red; font-size: 14px; font-family:" +
                            " Arial, sans-serif; " +
                            "border-bottom: 1px dashed Red;\" onclick=\"handleRedLink('"
                            + linkText + "')\">" + linkText + "</a>";
                    linkMatcher.appendReplacement(linkContent, replacement);
                }
            }
            catch (NullPointerException e){
                String replacement = "<a href=\"#\" style=\"" +
                        "text-decoration: none;" +
                        " color: blue; font-size: 14px; font-family: Arial, sans-serif; " +
                        "border-bottom: 1px dashed blue;\" onclick=\"handleLinkClick('"
                        + linkText + "')\">" + linkText + "</a>";
                linkMatcher.appendReplacement(linkContent, replacement);
            }
        }

        linkMatcher.appendTail(linkContent);

        // Converting ![alt](image.jpg) to a styled <img>
        String embedRegex = "<img src=\"(.+?)\" alt=\"(.*?)\" \\/>";
        Pattern embedPattern = Pattern.compile(embedRegex);
        Matcher embedMatcher = embedPattern.matcher(linkContent.toString());

        StringBuffer embedContent = new StringBuffer();

        while (embedMatcher.find()) {
            String embedText = embedMatcher.group(1);
            String altText = embedMatcher.group(2);
            try {
                EmbedFile file = server.getFile(collection.getName(), note.getNoteTitle(), embedText);
                String imgPath = "http://localhost:8080/api/files/" + file.getFileId() + "/embed";
                String replacement = "<img src=\"" + imgPath + "\" alt=\"" + altText + "\" />";
                embedMatcher.appendReplacement(embedContent, replacement);
            } catch (NotFoundException _) {
                String replacement = "![" + altText + "](" + embedText + ")";
                embedMatcher.appendReplacement(embedContent, replacement);
            }
        }

        embedMatcher.appendTail(embedContent);

        // Step 3: Add JavaScript for link handling
        String javascript = "<script>\n" +
                "function handleLinkClick(linkText) {\n" +
                "    // Call the Java function through the scene controller\n" +
                "    window.crtl.linkClick(linkText);\n" +
                "}\n" +
                "</script>";

        //a second script written by me and not ai
        javascript += "<script>\n" +
                "function handleTagClick(linkText) {\n" +
                "    window.crtl.tagClick(linkText);\n" +
                "}\n" +
                "</script>";
        //a third script written by me and not ai
        javascript += "<script>\n" +
                "function handleRedLink(linkText) {\n" +
                "    window.crtl.handleRedLink(linkText);\n" +
                "}\n" +
                "</script>";

        return embedContent + javascript ;
    }
}
