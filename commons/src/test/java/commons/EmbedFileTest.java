package commons;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class EmbedFileTest {
    private long idCounter;

    @BeforeEach
    public void setup() {
        idCounter = 0; //reset the id counter before each test
    }

    private EmbedFile createTestFile(String fileName, byte[] file, Note note, Collection collection){
        return new EmbedFile(fileName, file, note, collection, idCounter++);
    }
    private Note createTestNote(String noteTitle, String noteText){
        return new Note(noteTitle, noteText);
    }
    private Collection createTestCollection(String name){
        return new Collection(name);
    }

    Note n1 = createTestNote("title", "content");
    Collection c1 = createTestCollection("name");

    @Test
    public void equalsTest(){
        EmbedFile f1 = createTestFile("filename", new byte[]{68,69}, n1, c1);
        EmbedFile f2 = createTestFile("filename", new byte[]{68,69}, n1, c1);
        assertEquals(f1, f2);
    }

    @Test
    public void notEqualsTest(){
        EmbedFile f1 = createTestFile("filename", new byte[]{68,69}, n1, c1);
        EmbedFile f2 = createTestFile("filename", new byte[]{68,69}, n1, c1);
        f2.setFileName("anotherfilename");
        assertNotEquals(f1, f2);
    }

    @Test
    public void hashcodeTest(){
        EmbedFile f1 = createTestFile("filename", new byte[]{68,69}, n1, c1);
        EmbedFile f2 = createTestFile("filename", new byte[]{68,69}, n1, c1);
        assertEquals(f1.hashCode(), f2.hashCode());
    }

    @Test
    public void otherHashCodeTest(){
        EmbedFile f1 = createTestFile("filename", new byte[]{69,69}, n1, c1);
        EmbedFile f2 = createTestFile("filename", new byte[]{68,69}, n1, c1);
        assertNotEquals(f1.hashCode(), f2.hashCode());
    }

    @Test
    public void idTest(){
        EmbedFile f1 = createTestFile("filename", new byte[]{68,69}, n1, c1);
        EmbedFile f2 = createTestFile("filename", new byte[]{68,69}, n1, c1);
        assertNotEquals(f1.getFileId(), f2.getFileId());
    }
}
