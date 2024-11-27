package client.utils;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MarkdownUtilsTest {

    @DisplayName("Returns bold text")
    @Test
    public void shouldReturnHtml() {
        String markdown = "*cat*";
        String resultingHtml = MarkdownUtils.renderHtml(markdown);
        assertEquals(resultingHtml, "<p><em>cat</em></p>\n");
    }

    @DisplayName("Does not return bold text")
    @Test
    public void doesntReturn() {
        String markdown = "*cat";
        String resultingHtml = MarkdownUtils.renderHtml(markdown);
        assertEquals(resultingHtml, "<p>*cat</p>\n");
    }
}
