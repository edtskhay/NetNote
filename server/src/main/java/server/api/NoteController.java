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

        return noteService.getById(id);
    }

    @PostMapping
    public Note addNote(@RequestBody Note note) {
        try {
            noteService.getByName(note.getNoteTitle());
            note.nextTitleNumber();
            return addNote(note);
        }
        catch (NoSuchElementException e) {
            noteService.addNote(note);
            return note;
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
