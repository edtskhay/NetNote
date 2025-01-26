package client.utils;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MarkdownUtilsTest {
    
    private final MarkdownUtils markdownUtils = new MarkdownUtils();

    @Nested
    class testingHeadingsCorrect {
        @DisplayName("Returns heading 1")
        @Test
        public void doesReturnHeading1() {
            String markdown = "# cat";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<h1>cat</h1>\n" +
                    "<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script><script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script><script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Returns heading 2")
        @Test
        public void doesReturnHeading2() {
            String markdown = "## cat";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<h2>cat</h2>\n"+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Returns heading 3")
        @Test
        public void doesReturnHeading3() {
            String markdown = "### cat";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<h3>cat</h3>\n"+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Returns heading 4")
        @Test
        public void doesReturnHeading4() {
            String markdown = "#### cat";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<h4>cat</h4>\n"+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Returns heading 5")
        @Test
        public void doesReturnHeading5() {
            String markdown = "##### cat";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<h5>cat</h5>\n"+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Returns heading 6")
        @Test
        public void doesReturnHeading6() {
            String markdown = "###### cat";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals(resultingHtml, "<h6>cat</h6>\n"+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>");
            assertEquals("<h6>cat</h6>\n"+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Returns alternative heading 1")
        @Test
        public void doesReturnAlternativeHeading1() {
            String markdown = "cat\n=====";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<h1>cat</h1>\n"+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Returns alternative heading 2")
        @Test
        public void doesReturnAlternativeHeading2() {
            String markdown = "cat\n----";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<h2>cat</h2>\n"+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }
    }

    @Nested
    class testingHeadingsWrong {

        @DisplayName("Does not return Heading 1")
        @Test
        public void doesntReturnHeading1() {
            String markdown = "#cat";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<p><span style=\"display: inline-block; padding: 5px 10px; border-radius: 10px; background: linear-gradient(to bottom, #f0f0f0, #d0d0d0); border: 1px solid #999; font-size: 14px; font-family: Arial, sans-serif; color: #333; text-align: center; box-shadow: inset 0 1px 2px rgba(0, 0, 0, 0.1);\"onclick=\"handleTagClick('cat')\">cat</span></p>\n" +
                    "<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script><script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"+ "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Does not return Heading 2")
        @Test
        public void doesntReturnHeading2() {
            String markdown = "##cat";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<p>#<span style=\"display: inline-block; padding: 5px 10px; border-radius: 10px; background: linear-gradient(to bottom, #f0f0f0, #d0d0d0); border: 1px solid #999; font-size: 14px; font-family: Arial, sans-serif; color: #333; text-align: center; box-shadow: inset 0 1px 2px rgba(0, 0, 0, 0.1);\"onclick=\"handleTagClick('cat')\">cat</span></p>\n" +
                    "<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script><script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"+ "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Does not return Heading 6")
        @Test
        public void doesntReturnHeading6() {
            String markdown = "######cat";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<p>#####<span style=\"display: inline-block; padding: 5px 10px; border-radius: 10px; background: linear-gradient(to bottom, #f0f0f0, #d0d0d0); border: 1px solid #999; font-size: 14px; font-family: Arial, sans-serif; color: #333; text-align: center; box-shadow: inset 0 1px 2px rgba(0, 0, 0, 0.1);\"onclick=\"handleTagClick('cat')\">cat</span></p>\n" +
                    "<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script><script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"+ "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }
    }

    @Nested
    class testingParagraphs {
        @DisplayName("Returns 2 paragraphs")
        @Test
        public void returnsTwoParagraphs() {
            String markdown = "Paragraph 1\n\nParagraph 2";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<p>Paragraph 1</p>\n<p>Paragraph 2</p>\n"+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Returns 1 paragraph due to line breaks")
        @Test
        public void returnsOneParagraph() {
            String markdown = "Paragraph 1   \nParagraph 2";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<p>Paragraph 1<br />\nParagraph 2</p>\n"+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }
    }

    @Nested
    class testingBold {

        @DisplayName("Returns bold text using stars")
        @Test
        public void doesReturnBold1() {
            String markdown = "**cat**";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<p><strong>cat</strong></p>\n"+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Returns bold text using underscores")
        @Test
        public void doesReturnBold2() {
            String markdown = "__cat__";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<p><strong>cat</strong></p>\n"+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Returns bold text within a word using stars")
        @Test
        public void doesReturnBoldWithin() {
            String markdown = "cat**cat**cat";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<p>cat<strong>cat</strong>cat</p>\n"+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Does not return bold text")
        @Test
        public void doesntReturnBold() {
            String markdown = "**cat";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<p>**cat</p>\n"+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Wrong use of stars, so results in Italics")
        @Test
        public void doesntReturnBoldBecauseWrong() {
            String markdown = "**cat*";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<p>*<em>cat</em></p>\n"+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Returns bold text within a word using underscores (bad practice)")
        @Test
        public void doesntReturnBoldWithin() {
            String markdown = "cat__cat__cat";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<p>cat__cat__cat</p>\n"+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }
    }

    @Nested
    class testingItalics {

        @DisplayName("Returns Italics text using stars")
        @Test
        public void doesReturnItalics1() {
            String markdown = "*cat*";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<p><em>cat</em></p>\n"+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Returns Italics text using underscores")
        @Test
        public void doesReturnItalics2() {
            String markdown = "_cat_";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<p><em>cat</em></p>\n"+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Returns Italics within a word using stars")
        @Test
        public void doesReturnItalicsWithin1() {
            String markdown = "cat*cat*cat";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<p>cat<em>cat</em>cat</p>\n"+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Does not return Italics within a word (bad practice)")
        @Test
        public void doesReturnItalicsWithin2() {
            String markdown = "cat_cat_cat";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<p>cat_cat_cat</p>\n"+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Does not return Italics, wrong use of stars")
        @Test
        public void doesntReturnItalics() {
            String markdown = "cat*catcat";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<p>cat*catcat</p>\n"
                    +"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }
    }

    @Nested
    class testingBoldItalicsCorrect {

        @DisplayName("Returns text in bold and italics using stars")
        @Test
        public void doesReturnBoth1() {
            String markdown = "This is ***really important*** information.";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<p>This is <em><strong>really important</strong></em> information.</p>\n"+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Returns text in bold and italics using underscores")
        @Test
        public void doesReturnBoth2() {
            String markdown = "This is ___really important___ information.";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<p>This is <em><strong>really important</strong></em> information.</p>\n"
                    +"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Returns text in bold and italics using mixed")
        @Test
        public void doesReturnBoth3() {
            String markdown = "This is __*really important*__ information.";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<p>This is <strong><em>really important</em></strong> information.</p>\n"
                    +"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Returns text in bold and italics using mixed")
        @Test
        public void doesReturnBoth4() {
            String markdown = "This is _**really important**_ information.";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<p>This is <em><strong>really important</strong></em> information.</p>\n"
                    +"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Returns text in bold and italics using mixed")
        @Test
        public void doesReturnBoth5() {
            String markdown = "This is _***really important**_ information.";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<p>This is <em>*<strong>really important</strong></em> information.</p>\n"
                    +"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Returns text in bold and italics using mixed")
        @Test
        public void doesReturnBothWithin() {
            String markdown = "This is***really important***information.";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<p>This is<em><strong>really important</strong></em>information.</p>\n"
                    +"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }
    }

    @Nested
    class testingBoldItalicsWrong {

        @DisplayName("Does not return either (bad practice)")
        @Test
        public void returnsNeither() {
            String markdown = "This is___really important___information.";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<p>This is___really important___information.</p>\n"
                    +"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Does not return both, but returns Italics")
        @Test
        public void returnsItalicsOnly() {
            String markdown = "This is **_really important_*_ information.";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<p>This is **<em>really important</em>*_ information.</p>\n"
                    +"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

    }

    @Nested
    class testingBlockquotes {

        @DisplayName("Returns a single blockquote")
        @Test
        public void returnsSingleBlockquote() {
            String markdown = "> Testing single blockquotes.";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<blockquote>\n<p>Testing single blockquotes.</p>\n</blockquote>\n"
                    +"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Returns a blockquote with multiple paragraphs")
        @Test
        public void returnsMultipleParagraphBlockquote() {
            String markdown =
                "> Testing blockquote paragraphs 1.\n>\n> Testing blockquote paragraphs 2.";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("""
                    <blockquote>
                    <p>Testing blockquote paragraphs 1.</p>
                    <p>Testing blockquote paragraphs 2.</p>
                    </blockquote>
                    """+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Returns a nested blockquote")
        @Test
        public void returnsNestedBlockquote() {
            String markdown =
                "> Testing blockquote paragraphs 1.\n>\n>> Testing blockquote paragraphs 2.";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("""
                    <blockquote>
                    <p>Testing blockquote paragraphs 1.</p>
                    <blockquote>
                    <p>Testing blockquote paragraphs 2.</p>
                    </blockquote>
                    </blockquote>
                    """+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Returns a blockquote with other elements")
        @Test
        public void returnsBlockquoteWithElements() {
            String markdown = """
                > #### Heading 4
                >
                > - List element 1.
                > - List element 2.
                >
                > *Testing* blockquote with **elements**.""";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("""
                    <blockquote>
                    <h4>Heading 4</h4>
                    <ul>
                    <li>List element 1.</li>
                    <li>List element 2.</li>
                    </ul>
                    <p><em>Testing</em> blockquote with <strong>elements</strong>.</p>
                    </blockquote>
                    """+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }
    }

    @Nested
    class testingOrderedLists {

        @DisplayName("Returns ordered list (with initially correct numbering)")
        @Test
        public void returnsOrderedList1() {
            String markdown = """
                1. Item 1
                2. Item 2
                3. Item 3
                """;
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("""
                    <ol>
                    <li>Item 1</li>
                    <li>Item 2</li>
                    <li>Item 3</li>
                    </ol>
                    """+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Returns ordered list (with initially same-number numbering)")
        @Test
        public void returnsOrderedList2() {
            String markdown = """
                1. Item 1
                1. Item 2
                1. Item 3
                """;
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("""
                    <ol>
                    <li>Item 1</li>
                    <li>Item 2</li>
                    <li>Item 3</li>
                    </ol>
                    """+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Returns ordered list with indented items")
        @Test
        public void returnsOrderedIndentedList() {
            String markdown = """
                1. Item 1
                2. Item 2
                    1. Indented item 1
                    2. Indented item 2
                3. Item 3
                """;
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("""
                    <ol>
                    <li>Item 1</li>
                    <li>Item 2
                    <ol>
                    <li>Indented item 1</li>
                    <li>Indented item 2</li>
                    </ol>
                    </li>
                    <li>Item 3</li>
                    </ol>
                    """+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Returns ordered list (bad practice, because not always supported)")
        @Test
        public void doesntReturnOrderedList1() {
            String markdown = """
                1) Item 1
                2) Item 2
                3) Item 3
                """;
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("""
                <ol>
                <li>Item 1</li>
                <li>Item 2</li>
                <li>Item 3</li>
                </ol>
                """+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Does not return ordered list, wrong use of spaces")
        @Test
        public void doesntReturnOrderedList2() {
            String markdown = """
                1.Item 1
                2.Item 2
                3.Item 3
                """;
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("""
                    <p>1.Item 1
                    2.Item 2
                    3.Item 3</p>
                    """+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }
    }

    @Nested
    class testingUnorderedLists {

        @DisplayName("Returns unordered list using dashes")
        @Test
        public void returnsUnorderedList1() {
            String markdown = """
                - Item 1
                - Item 2
                - Item 3
                """;
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("""
                    <ul>
                    <li>Item 1</li>
                    <li>Item 2</li>
                    <li>Item 3</li>
                    </ul>
                    """+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Returns unordered list using stars")
        @Test
        public void returnsUnorderedList2() {
            String markdown = """
                * Item 1
                * Item 2
                * Item 3
                """;
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("""
                    <ul>
                    <li>Item 1</li>
                    <li>Item 2</li>
                    <li>Item 3</li>
                    </ul>
                    """+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Returns unordered list using plus's")
        @Test
        public void returnsUnorderedList3() {
            String markdown = """
                + Item 1
                + Item 2
                + Item 3
                """;
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("""
                    <ul>
                    <li>Item 1</li>
                    <li>Item 2</li>
                    <li>Item 3</li>
                    </ul>
                    """+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Returns unordered list with indented items")
        @Test
        public void returnsUnorderedIndentedList() {
            String markdown = """
                - Item 1
                - Item 2
                    - Indented item 1
                    - Indented item 2
                - Item 3
                """;
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("""
                    <ul>
                    <li>Item 1</li>
                    <li>Item 2
                    <ul>
                    <li>Indented item 1</li>
                    <li>Indented item 2</li>
                    </ul>
                    </li>
                    <li>Item 3</li>
                    </ul>
                    """+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Returns unordered list (bad practice, because actually returns 4 lists with 1 element)")
        @Test
        public void doesntReturnUnordered() {
            String markdown = """
                + First item
                * Second item
                - Third item
                + Fourth item
                """;
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("""
                    <ul>
                    <li>First item</li>
                    </ul>
                    <ul>
                    <li>Second item</li>
                    </ul>
                    <ul>
                    <li>Third item</li>
                    </ul>
                    <ul>
                    <li>Fourth item</li>
                    </ul>
                    """+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }
    }

    @Nested
    class testingListsMixed {

        @DisplayName("Returns ordered list with indented unordered list")
        @Test
        public void returnsOrderedWithUnordered() {
            String markdown = """
                1. Item 1
                2. Item 2
                    - Indented item 1
                    - Indented item 2
                3. Item 3
                """;
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("""
                    <ol>
                    <li>Item 1</li>
                    <li>Item 2
                    <ul>
                    <li>Indented item 1</li>
                    <li>Indented item 2</li>
                    </ul>
                    </li>
                    <li>Item 3</li>
                    </ol>
                    """+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Returns unordered list with indented ordered list")
        @Test
        public void returnsUnorderedWithOrdered() {
            String markdown = """
                - Item 1
                - Item 2
                    1. Indented item 1
                    2. Indented item 2
                - Item 3
                """;
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("""
                    <ul>
                    <li>Item 1</li>
                    <li>Item 2
                    <ol>
                    <li>Indented item 1</li>
                    <li>Indented item 2</li>
                    </ol>
                    </li>
                    <li>Item 3</li>
                    </ul>
                    """+"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }
    }

    @Nested
    class testingCodeBlocks {

        @DisplayName("Returns text with inline code block")
        @Test
        public void returnsInlineCode() {
            String markdown = "Testing inline `code` blocks.";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<p>Testing inline <code>code</code> blocks.</p>\n"
                    +"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }

        @DisplayName("Returns text with inline code block (escaping backticks)")
        @Test
        public void returnsInlineCode1() {
            String markdown = "``Hello `code` in my test.``";
            String resultingHtml = markdownUtils.renderHtml(markdown,null, null, null);
            assertEquals("<p><code>Hello `code` in my test.</code></p>\n"
                    +"<script>\n" +
                    "function handleLinkClick(linkText) {\n" +
                    "    // Call the Java function through the scene controller\n" +
                    "    window.crtl.linkClick(linkText);\n" +
                    "}\n" +
                    "</script>"+"<script>\n" +
                    "function handleTagClick(linkText) {\n" +
                    "    window.crtl.tagClick(linkText);\n" +
                    "}\n" +
                    "</script>"
                    + "<script>\n" +
                    "function handleRedLink(linkText) {\n" +
                    "    window.crtl.handleRedLink(linkText);\n" +
                    "}\n" +
                    "</script>", resultingHtml);
        }
    }


}
