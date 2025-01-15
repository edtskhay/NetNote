package server.api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import server.service.CollectionService;
import server.service.EmbedFileService;
import server.service.NoteService;
import commons.Note;
import org.springframework.beans.factory.annotation.Autowired;
import commons.Collection;

import java.util.*;

@RestController
@RequestMapping("api/notes")
public class NoteController {

    private final NoteService noteService;
    private final CollectionService collectionService;
    private final EmbedFileService fileService;

    @Autowired
    public NoteController(NoteService noteService, CollectionService collectionService,
                          EmbedFileService fileService) {
        this.noteService = noteService;
        this.collectionService = collectionService;
        this.fileService = fileService;
    }

    @GetMapping(path = { "", "/" })
    public ResponseEntity<List<Note>> getAll() {
        return ResponseEntity.ok(noteService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Note> getById(@PathVariable("id") Long id) {
        try { return ResponseEntity.ok(noteService.getById(id)); }
        catch (NoSuchElementException _) { return ResponseEntity.badRequest().build(); }
    }

    @PostMapping("/add/{collectionName}")
    public ResponseEntity<Note> addNote(@RequestBody Note note, @PathVariable String collectionName) {
        Collection collection = collectionService.getByName(collectionName);
        try {
            return ResponseEntity.ok(noteService.addNote(note, collection));
        }
        catch (Exception e) {
            note.nextTitleNumber();
            return addNote(note, collectionName);
        }
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable("id") Long id) {
        fileService.deleteAllByNoteId(id);
        noteService.deleteById(id);
    }

    @PatchMapping
    public ResponseEntity<Note> updateNote(@RequestBody Note note) {
        noteService.updateNote(note);
        return ResponseEntity.ok(note);
    }

    @PostMapping("/transfer/{id}/{collectionName}")
    public void transferNote(@PathVariable("id") Long id, @PathVariable("collectionName") String collectionName) {
        Collection collection = collectionService.getByName(collectionName);
        noteService.transferNote(id, collection);
    }

}
