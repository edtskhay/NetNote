package server.service;

import org.springframework.stereotype.Service;
import commons.Note;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class NoteService {

    private ArrayList<Note> noteList;

    private NoteService(ArrayList<Note> noteList) {
        this.noteList= noteList;
        noteList.add(new Note(1L, "Test Note", "This is a test note"));
        noteList.add(new Note(2L, "Test Note 2", "This is also a test note"));
    }

    public List<Note> getAll() {
        return noteList;
    }

    public ArrayList<Note> getById(Long id) {
        ArrayList<Note> returnNote = new ArrayList<Note>(noteList.stream()
                .filter(note -> Objects.equals(note.getId(), id)).toList());
        return returnNote;
    }
}
