package server.api;

import commons.Note;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import server.database.EmbedFileRepository;
import server.service.CollectionService;
import server.service.EmbedFileService;
import server.service.NoteService;

import java.util.List;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.http.HttpStatus.BAD_REQUEST;

public class NoteControllerTest {

    private TestNoteRepository repository;
    private TestCollectionRepository collectionRepo;
    private NoteController controller;

    @BeforeEach
    public void setup() {
        repository = new TestNoteRepository();
        repository.setup();
        controller = new NoteController(new NoteService(repository),
                new CollectionService(collectionRepo),
                new EmbedFileService());
    }

    /**
     * Test for getting a note by ID.
     */
    @Test
    public void findByNoteIdTest() {
        var result = controller.getById(1L);
        Note expected = repository.getNotes().getFirst();

        assertEquals(expected, result.getBody());
    }

    /**
     * Test for getting a non-existent note with a non-existent ID.
     */
    @Test
    public void findByNonExistingNoteIdTest() {
        var result = controller.getById(10L);
        assertEquals(BAD_REQUEST, result.getStatusCode());
    }

    /**
     * Test for updating an existing note.
     */
    @Test
    public void updateNoteTest() {
        Note note = controller.getById(1L).getBody();
        assert note != null;
        note.setNoteTitle("Untitled 2");
        var result = controller.updateNote(note);
        assertEquals("Untitled 2", Objects.requireNonNull(result.getBody()).getNoteTitle());
    }

    /**
     * Test for deleting a note.
     */
    @Test
    public void deleteNoteTest() {
//        Note deletedNote = controller.getById(1L).getBody();
//        controller.deleteById(1L);
//        List<Note> result = controller.getAll().getBody();
//        assert result != null;
//        assertFalse(result.contains(deletedNote));

        // TODO create test repository for embedded files, in order to test this method
    }
}
