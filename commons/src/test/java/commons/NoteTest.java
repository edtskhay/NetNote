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
    @Test
    void testNextTitleNumber(){
        Note note = new Note((long)1,"title(1)","");
        Note expected = new Note((long)1,"title(2)","");
        note.nextTitleNumber();
        assertEquals(expected,note);
    }
    @Test
    void testNextTitleNumber2(){
        Note note = new Note((long)1,"title(1) ","");
        Note expected = new Note((long)1,"title(1) (1)","");
        note.nextTitleNumber();
        assertEquals(expected,note);
    }
    @Test
    void testNextTitleNumber3(){
        Note note = new Note((long)1,"title","");
        Note expected = new Note((long)1,"title(1)","");
        note.nextTitleNumber();
        assertEquals(expected,note);
    }
    @Test
    void testNextTitleNumber4(){
        Note note = new Note((long)1,"title(10)","");
        Note expected = new Note((long)1,"title(11)","");
        note.nextTitleNumber();
        assertEquals(expected,note);
    }

    @Test
    void testhashcodeSame(){
        Note note = new Note((long)1,"title(1)","");
        int expected = new Note((long)1,"title(1)","").hashCode();
        assertEquals(expected,note.hashCode());
    }
    @Test
    void testhashcodeDiffrent(){
        Note note = new Note((long)1,"title(1)","");
        int unexpected = new Note((long)1,"title","").hashCode();
        assertNotEquals(unexpected,note.hashCode());
    }
}