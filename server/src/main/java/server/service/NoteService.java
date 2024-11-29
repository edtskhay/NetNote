package server.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import commons.Note;
import server.database.NoteRepository;

import java.util.List;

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

    public void deleteById(Long id) { noteRepo.deleteById(id); }

    public void updateNote(Note note) {
        noteRepo.save(note);
    }
}
