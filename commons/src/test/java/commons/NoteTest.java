package commons;

import org.junit.jupiter.api.Test;

import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

class NoteTest {

    @Test
    void testToStringNoTextNoId() {
        Note n = new Note("title","");
        assertEquals("title",n.toString());
    }
    @Test
    void testToStringWithTextNoId() {
        Note n = new Note("title","asjkdksdf");
        assertEquals("title",n.toString());
    }
    @Test
    void testToStringWithIdNoText() {
        Note n = new Note((long)1,"nottitle","");
        assertEquals("nottitle",n.toString());
    }
    @Test
    void test4ToStringSetText() {
        Note n = new Note("title","");
        n.setNoteTitle("test");
        assertEquals("test",n.toString());
        assertNotEquals("title",n.toString());
    }
    @Test
    void test5ToStringSetTextSetId() {
        Note n = new Note((long)1,"title","");
        n.setNoteText("nottitle");
        n.setNoteId((long) Objects.hash("nottitle"));
        assertEquals("title",n.toString());
    }
}