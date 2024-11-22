package server.api;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import commons.Note;
import server.service.NoteService;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("api/notes")
public class NoteController {

    private final NoteService noteService;


    @Autowired
    public NoteController(NoteService noteService, ArrayList<Note> notes) {
        this.noteService  = noteService;
    }

    @GetMapping(path = { "", "/" })
    public List<Note> getAll() {
        return noteService.getAll();
    }

    @GetMapping("/{id}")
    public ArrayList<Note> getById(@PathVariable("id") Long id) {
        return noteService.getById(id);
    }


}
