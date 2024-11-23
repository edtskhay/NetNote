package server.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import commons.Note;
import server.database.NoteRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class NoteService {


    @Autowired
    NoteRepository noteRepo;

    public List<Note> getAll() {
        return noteRepo.findAll();
    }

    public Note getById(Long id) {
       return noteRepo.findById(id).orElse(new Note());
    }

    public void addNote(Note note){
        noteRepo.save(note);
    }

}
