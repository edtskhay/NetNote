package server.api;

import org.springframework.web.bind.annotation.*;
import server.service.NoteService;
import commons.Note;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.*;

@RestController
@RequestMapping("api/notes")
public class NoteController {


    private final NoteService noteService;

    @Autowired
    public NoteController(NoteService noteService) {
        this.noteService = noteService;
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
        try {
            noteService.addNote(note);
            return note;
        }
        catch (Exception e) {
            note.nextTitleNumber();
            return addNote(note);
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
}
