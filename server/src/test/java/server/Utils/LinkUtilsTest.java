package server.Utils;

import commons.Note;
import org.junit.jupiter.api.Test;
import server.Utils.LinkUtils;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
class LinkUtilsTest {

    private LinkUtils linkUtils = new LinkUtils();

    @Test
    public void testFindReplace() {
        ArrayList<Note> expected = new ArrayList<Note>();
        expected.add(new Note("ti1","te1"));
        expected.add(new Note("ti2","te2,[[ti3]]"));
        ArrayList<Note> result = new ArrayList<Note>();
        result.add(new Note("ti1","te1"));
        result.add(new Note("ti2","te2,[[ti1]]"));
        linkUtils.findReplace(result,"[[ti1]]","[[ti3]]");
        assertEquals(expected,result);
    }

}