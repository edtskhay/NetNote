package client.utils;

import org.commonmark.node.Node;
import org.commonmark.parser.Parser;
import org.commonmark.renderer.html.HtmlRenderer;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MarkdownUtils {

    public static String renderHtml(String markdown,ServerUtils server) {
        Parser parser = Parser.builder().build();
        Node document = parser.parse(markdown);
        HtmlRenderer renderer = HtmlRenderer.builder().escapeHtml(true).build();
        String HtmlText = renderer.render(document);
        return convertMarkdownWithLinks(HtmlText,server);
    }

    /**
     * the function takes a ready html and add buttons and links to it
     * @param htmlContent previues html
     * @param server server to cheak if the note exist
     * @return new html with ther relvent changes
     */
    public static String convertMarkdownWithLinks(String htmlContent,ServerUtils server) {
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
                    "box-shadow: inset 0 1px 2px rgba(0, 0, 0, 0.1);\"onclick=\"handleTagClick('" + word + "')\">" + word + "</span>";
            wordMatcher.appendReplacement(updatedContent, replacement);
        }
        wordMatcher.appendTail(updatedContent);

        // Step 2: Convert [[words ... words]] to a styled <a> (link)
        String linkRegex = "\\[\\[(.+?)\\]\\]";
        Pattern linkPattern = Pattern.compile(linkRegex);
        Matcher linkMatcher = linkPattern.matcher(updatedContent.toString());

        StringBuffer finalContent = new StringBuffer();

        while (linkMatcher.find()) {
            String linkText = linkMatcher.group(1);
            try {
                if (server.hasNote(linkText)) {
                    String replacement = "<a href=\"#\" style=\"text-decoration: none; color: blue; font-size: 14px; font-family: Arial, sans-serif; " +
                            "border-bottom: 1px dashed blue;\" onclick=\"handleLinkClick('" + linkText + "')\">" + linkText + "</a>";
                    linkMatcher.appendReplacement(finalContent, replacement);
                }
                else {
                    String replacement = "<a href=\"#\" style=\"text-decoration: none; color: red; font-size: 14px; font-family: Arial, sans-serif; " +
                            "border-bottom: 1px dashed red;\">" + linkText + "</a>";
                    linkMatcher.appendReplacement(finalContent, replacement);
                }
            }
            catch (NullPointerException e){
                String replacement = "<a href=\"#\" style=\"text-decoration: none; color: blue; font-size: 14px; font-family: Arial, sans-serif; " +
                        "border-bottom: 1px dashed blue;\" onclick=\"handleLinkClick('" + linkText + "')\">" + linkText + "</a>";
                linkMatcher.appendReplacement(finalContent, replacement);
            }
        }
        linkMatcher.appendTail(finalContent);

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
                "    window.crtl.TagClick(linkText);\n" +
                "}\n" +
                "</script>";

        return finalContent.toString() + javascript ;
    }
}
