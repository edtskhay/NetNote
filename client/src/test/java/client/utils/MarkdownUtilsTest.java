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

        @DisplayName("Returns bold text within a word using stars")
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

        @DisplayName("Returns bold text within a word using underscores (bad practice)")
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

        @DisplayName("Returns Italics within a word using stars")
        @Test
        public void doesReturnItalicsWithin1() {
            String markdown = "cat*cat*cat";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<p>cat<em>cat</em>cat</p>\n");
        }

        @DisplayName("Does not return Italics within a word (bad practice)")
        @Test
        public void doesReturnItalicsWithin2() {
            String markdown = "cat_cat_cat";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<p>cat_cat_cat</p>\n");
        }

        @DisplayName("Does not return Italics, wrong use of stars")
        @Test
        public void doesntReturnItalics() {
            String markdown = "cat*catcat";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<p>cat*catcat</p>\n");
        }
    }

    @Nested
    class testingBoldItalicsCorrect {

        @DisplayName("Returns text in bold and italics using stars")
        @Test
        public void doesReturnBoth1() {
            String markdown = "This is ***really important*** information.";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<p>This is <em><strong>really important</strong></em> information.</p>\n");
        }

        @DisplayName("Returns text in bold and italics using underscores")
        @Test
        public void doesReturnBoth2() {
            String markdown = "This is ___really important___ information.";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<p>This is <em><strong>really important</strong></em> information.</p>\n");
        }

        @DisplayName("Returns text in bold and italics using mixed")
        @Test
        public void doesReturnBoth3() {
            String markdown = "This is __*really important*__ information.";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<p>This is <strong><em>really important</em></strong> information.</p>\n");
        }

        @DisplayName("Returns text in bold and italics using mixed")
        @Test
        public void doesReturnBoth4() {
            String markdown = "This is _**really important**_ information.";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<p>This is <em><strong>really important</strong></em> information.</p>\n");
        }

        @DisplayName("Returns text in bold and italics using mixed")
        @Test
        public void doesReturnBoth5() {
            String markdown = "This is _***really important**_ information.";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<p>This is <em>*<strong>really important</strong></em> information.</p>\n");
        }

        @DisplayName("Returns text in bold and italics using mixed")
        @Test
        public void doesReturnBothWithin() {
            String markdown = "This is***really important***information.";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<p>This is<em><strong>really important</strong></em>information.</p>\n");
        }
    }

    @Nested
    class testingBoldItalicsWrong {

        @DisplayName("Does not return either (bad practice)")
        @Test
        public void returnsNeither() {
            String markdown = "This is___really important___information.";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<p>This is___really important___information.</p>\n");
        }

        @DisplayName("Does not return both, but returns Italics")
        @Test
        public void returnsItalicsOnly() {
            String markdown = "This is **_really important_*_ information.";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<p>This is **<em>really important</em>*_ information.</p>\n");
        }

    }

    @Nested
    class testingBlockquotes {

        @DisplayName("Returns a single blockquote")
        @Test
        public void returnsSingleBlockquote() {
            String markdown = "> Testing single blockquotes.";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, "<blockquote>\n<p>Testing single blockquotes.</p>\n</blockquote>\n");
        }

        @DisplayName("Returns a blockquote with multiple paragraphs")
        @Test
        public void returnsMultipleParagraphBlockquote() {
            String markdown = "> Testing blockquote paragraphs 1.\n>\n> Testing blockquote paragraphs 2.";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, """
                    <blockquote>
                    <p>Testing blockquote paragraphs 1.</p>
                    <p>Testing blockquote paragraphs 2.</p>
                    </blockquote>
                    """);
        }

        @DisplayName("Returns a nested blockquote")
        @Test
        public void returnsNestedBlockquote() {
            String markdown = "> Testing blockquote paragraphs 1.\n>\n>> Testing blockquote paragraphs 2.";
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, """
                    <blockquote>
                    <p>Testing blockquote paragraphs 1.</p>
                    <blockquote>
                    <p>Testing blockquote paragraphs 2.</p>
                    </blockquote>
                    </blockquote>
                    """);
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
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, """
                    <blockquote>
                    <h4>Heading 4</h4>
                    <ul>
                    <li>List element 1.</li>
                    <li>List element 2.</li>
                    </ul>
                    <p><em>Testing</em> blockquote with <strong>elements</strong>.</p>
                    </blockquote>
                    """);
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
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, """
                    <ol>
                    <li>Item 1</li>
                    <li>Item 2</li>
                    <li>Item 3</li>
                    </ol>
                    """);
        }

        @DisplayName("Returns ordered list (with initially same-number numbering)")
        @Test
        public void returnsOrderedList2() {
            String markdown = """
                    1. Item 1
                    1. Item 2
                    1. Item 3
                    """;
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, """
                    <ol>
                    <li>Item 1</li>
                    <li>Item 2</li>
                    <li>Item 3</li>
                    </ol>
                    """);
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
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, """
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
                    """);
        }

        @DisplayName("Returns ordered list (bad practice, because not always supported)")
        @Test
        public void doesntReturnOrderedList1() {
            String markdown = """
                1) Item 1
                2) Item 2
                3) Item 3
                """;
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, """
                <ol>
                <li>Item 1</li>
                <li>Item 2</li>
                <li>Item 3</li>
                </ol>
                """);
        }

        @DisplayName("Does not return ordered list, wrong use of spaces")
        @Test
        public void doesntReturnOrderedList2() {
            String markdown = """
                    1.Item 1
                    2.Item 2
                    3.Item 3
                    """;
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, """
                    <p>1.Item 1
                    2.Item 2
                    3.Item 3</p>
                    """);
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
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, """
                    <ul>
                    <li>Item 1</li>
                    <li>Item 2</li>
                    <li>Item 3</li>
                    </ul>
                    """);
        }

        @DisplayName("Returns unordered list using stars")
        @Test
        public void returnsUnorderedList2() {
            String markdown = """
                    * Item 1
                    * Item 2
                    * Item 3
                    """;
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, """
                    <ul>
                    <li>Item 1</li>
                    <li>Item 2</li>
                    <li>Item 3</li>
                    </ul>
                    """);
        }

        @DisplayName("Returns unordered list using plus's")
        @Test
        public void returnsUnorderedList3() {
            String markdown = """
                    + Item 1
                    + Item 2
                    + Item 3
                    """;
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, """
                    <ul>
                    <li>Item 1</li>
                    <li>Item 2</li>
                    <li>Item 3</li>
                    </ul>
                    """);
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
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, """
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
                    """);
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
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, """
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
                    """);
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
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, """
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
                    """);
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
            String resultingHtml = MarkdownUtils.renderHtml(markdown);
            assertEquals(resultingHtml, """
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
                    """);
        }
    }


}
