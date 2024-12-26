package client.utils;

import org.commonmark.node.Node;
import org.commonmark.parser.Parser;
import org.commonmark.renderer.html.HtmlRenderer;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MarkdownUtils {

    public static String renderHtml(String markdown) {
        Parser parser = Parser.builder().build();
        Node document = parser.parse(markdown);
        HtmlRenderer renderer = HtmlRenderer.builder().build();
        String HtmlText = renderer.render(document);
        return convertMarkdown(HtmlText);
    }

    public static String convertMarkdown(String htmlContent) {
        //this method was made by chatgpt

        // Regular expression to match #word patterns
        String regex = "#(\\w+)";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(htmlContent);

        // StringBuilder to store the updated content
        StringBuffer updatedContent = new StringBuffer();

        // Replace matches with styled HTML elements
        while (matcher.find()) {
            String word = matcher.group(1); // Capture the word after #
            String replacement = "<span style=\"display: inline-block; padding: 5px 10px; border-radius: 10px; " +
                    "background: linear-gradient(to bottom, #f0f0f0, #d0d0d0); border: 1px solid #999; " +
                    "font-size: 14px; font-family: Arial, sans-serif; color: #333; text-align: center; " +
                    "box-shadow: inset 0 1px 2px rgba(0, 0, 0, 0.1);\">" + word + "</span>";
            matcher.appendReplacement(updatedContent, replacement);
        }
        matcher.appendTail(updatedContent);

        return updatedContent.toString();
    }
}
