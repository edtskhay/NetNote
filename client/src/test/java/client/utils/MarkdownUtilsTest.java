package client.utils;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MarkdownUtilsTest {

    @Nested
    class testingHeadingsCorrect {
        @DisplayName("Returns heading 1")
        @Test
        public void doesReturnHeading1() {
            String markdown = "# cat";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<h1>cat</h1>\n");
        }

        @DisplayName("Returns heading 2")
        @Test
        public void doesReturnHeading2() {
            String markdown = "## cat";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<h2>cat</h2>\n");
        }

        @DisplayName("Returns heading 3")
        @Test
        public void doesReturnHeading3() {
            String markdown = "### cat";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<h3>cat</h3>\n");
        }

        @DisplayName("Returns heading 4")
        @Test
        public void doesReturnHeading4() {
            String markdown = "#### cat";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<h4>cat</h4>\n");
        }

        @DisplayName("Returns heading 5")
        @Test
        public void doesReturnHeading5() {
            String markdown = "##### cat";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<h5>cat</h5>\n");
        }

        @DisplayName("Returns heading 6")
        @Test
        public void doesReturnHeading6() {
            String markdown = "###### cat";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<h6>cat</h6>\n");
        }

        @DisplayName("Returns alternative heading 1")
        @Test
        public void doesReturnAlternativeHeading1() {
            String markdown = "cat\n=====";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<h1>cat</h1>\n");
        }

        @DisplayName("Returns alternative heading 2")
        @Test
        public void doesReturnAlternativeHeading2() {
            String markdown = "cat\n----";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<h2>cat</h2>\n");
        }
    }

    @Nested
    class testingHeadingsWrong {

        @DisplayName("Does not return Heading 1")
        @Test
        public void doesntReturnHeading1() {
            String markdown = "#cat";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<p>#cat</p>\n");
        }

        @DisplayName("Does not return Heading 2")
        @Test
        public void doesntReturnHeading2() {
            String markdown = "##cat";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<p>##cat</p>\n");
        }

        @DisplayName("Does not return Heading 6")
        @Test
        public void doesntReturnHeading6() {
            String markdown = "######cat";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<p>######cat</p>\n");
        }
    }

    @Nested
    class testingParagraphs {
        @DisplayName("Returns 2 paragraphs")
        @Test
        public void returnsTwoParagraphs() {
            String markdown = "Paragraph 1\n\nParagraph 2";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<p>Paragraph 1</p>\n<p>Paragraph 2</p>\n");
        }

        @DisplayName("Returns 1 paragraph due to line breaks")
        @Test
        public void returnsOneParagraph() {
            String markdown = "Paragraph 1   \nParagraph 2";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<p>Paragraph 1<br />\nParagraph 2</p>\n");
        }
    }

    @Nested
    class testingBold {

        @DisplayName("Returns bold text using stars")
        @Test
        public void doesReturnBold1() {
            String markdown = "**cat**";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<p><strong>cat</strong></p>\n");
        }

        @DisplayName("Returns bold text using underscores")
        @Test
        public void doesReturnBold2() {
            String markdown = "__cat__";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<p><strong>cat</strong></p>\n");
        }

        @DisplayName("Returns bold text within a word")
        @Test
        public void doesReturnBoldWithin() {
            String markdown = "cat**cat**cat";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<p>cat<strong>cat</strong>cat</p>\n");
        }

        @DisplayName("Does not return bold text")
        @Test
        public void doesntReturnBold() {
            String markdown = "**cat";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<p>**cat</p>\n");
        }

        @DisplayName("Wrong use of stars, so results in Italics")
        @Test
        public void doesntReturnBoldBecauseWrong() {
            String markdown = "**cat*";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<p>*<em>cat</em></p>\n");
        }

        @DisplayName("Returns bold text within a word")
        @Test
        public void doesntReturnBoldWithin() {
            String markdown = "cat__cat__cat";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<p>cat__cat__cat</p>\n");
        }
    }

    @Nested
    class testingItalics {

        @DisplayName("Returns Italics text using stars")
        @Test
        public void doesReturnItalics1() {
            String markdown = "*cat*";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<p><em>cat</em></p>\n");
        }

        @DisplayName("Returns Italics text using underscores")
        @Test
        public void doesReturnItalics2() {
            String markdown = "_cat_";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<p><em>cat</em></p>\n");
        }
    }

}
