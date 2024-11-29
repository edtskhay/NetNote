package commons;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NoteTest {

    @Test
    void test1ToString() {
        Note n = new Note("title","");
        assertEquals("title",n.toString());
    }
    @Test
    void test2ToString() {
        Note n = new Note("title","asjkdksdf");
        assertEquals("title",n.toString());
    }
    @Test
    void test3ToString() {
        Note n = new Note((long)1,"nottitle","");
        assertEquals("nottitle",n.toString());
    }
}