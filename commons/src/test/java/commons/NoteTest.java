package commons;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NoteTest {

    @Test
    void testToString() {
        Note n = new Note("title","");
        assertEquals("title",n.toString());
    }
}