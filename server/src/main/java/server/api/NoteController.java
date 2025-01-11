package server.api;

import org.springframework.web.bind.annotation.*;
import server.service.CollectionService;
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

    @Autowired
    public NoteController(NoteService noteService, CollectionService collectionService) {
        this.noteService = noteService;
        this.collectionService = collectionService;
    }

    @GetMapping(path = { "", "/" })
    public List<Note> getAll() {
        return noteService.getAll();
    }

    @GetMapping("/{id}")
    public Note getById(@PathVariable("id") Long id) {
        try { return noteService.getById(id); }
        catch (NoSuchElementException _) { return new Note(); }
    }

    @PostMapping
    public Note addNote(@RequestBody Note note) {
        Collection defaultCollection = collectionService.getDefault();
        try {
            return noteService.addNote(note, defaultCollection);
        }
        catch (Exception e) {
            note.nextTitleNumber();
            return addNote(note);
        }
    }

    @PostMapping("/{collectionName}")
    public Note addNote(@RequestBody Note note, @PathVariable String collectionName) {
        Collection collection = collectionService.getByName(collectionName);
        try {
            return noteService.addNote(note, collection);
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
            note.nextTitleNumber();
            return addNote(note, collectionName);
        }
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable("id") Long id) {
        noteService.deleteById(id);
    }

    @PatchMapping
    public Note updateNote(@RequestBody Note note) {
        noteService.updateNote(note);
        return note;
    }

    @PostMapping("/transfer/{id}/{collectionName}")
    public void transferNote(@PathVariable("id") Long id, @PathVariable("collectionName") String collectionName) {
        Collection collection = collectionService.getByName(collectionName);
        noteService.transferNote(id, collection);
    }

}
