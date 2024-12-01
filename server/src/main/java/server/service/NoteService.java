package server.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import commons.Note;
import server.database.NoteRepository;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class NoteService {


    @Autowired
    NoteRepository noteRepo;

    public List<Note> getAll() {
        return noteRepo.findAll();
    }

    public Note getById(Long id) throws NoSuchElementException {
        return noteRepo.findById(id).orElseThrow();
    }

    public void addNote(Note note){
        noteRepo.save(note);
    }

    public void deleteById(Long id) { noteRepo.deleteById(id); }

    public void updateNote(Note note) {
        noteRepo.save(note);
    }
}
