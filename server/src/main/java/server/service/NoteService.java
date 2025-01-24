package server.service;

import commons.Collection;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import commons.Note;
import server.Utils.LinkUtils;
import server.database.NoteRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class NoteService {

    @Autowired
    NoteRepository noteRepo;
    private LinkUtils linkUtils = new LinkUtils();


    /**
     * Constructor for NoteService (for testing purposes only).
     * @param noteRepo
     */
    public NoteService(NoteRepository noteRepo) {
        this.noteRepo = noteRepo;
    }

    public List<Note> getAll() {
        return noteRepo.findAll();
    }

    public Note getById(Long id) throws NoSuchElementException {
        return noteRepo.findById(id).orElseThrow();
    }

    public Note addNote(Note note, Collection collection) {
        note.setCollection(collection);
        if (note.getNoteId() != null &&
                noteRepo.findById(note.getNoteId()).isPresent() &&
                (!note.getNoteTitle().equals(
                        noteRepo.findById(note.getNoteId()).get().getNoteTitle()))) {
            String newTitle = note.getNoteTitle();
            String oldTitle = noteRepo.findById(note.getNoteId()).get().getNoteTitle();
            linkUtils.findReplace(note,
                    "[[" + oldTitle + "]]", "[[" + newTitle + "]]");
            noteRepo.save(note);

            ArrayList<Note> notes = new ArrayList<>(noteRepo.findAll());
            for (int i = 0; i < notes.size(); i++) {
                noteRepo.save(linkUtils.findReplace(notes.get(i),
                        "[[" + oldTitle + "]]",
                        "[[" + newTitle + "]]"));
            }

        } else {
            noteRepo.save(note);
        }
        return noteRepo.getById(note.getNoteId());
    }

    public void deleteById(Long id) {
        noteRepo.deleteById(id);
    }

    public void updateNote(Note note) {
        noteRepo.save(note);
    }

    /**
     * get a note by its name
     *
     * @param name name of the note
     * @return note with that name if there is one
     * @throws NoSuchElementException if there is no note with that name
     */
    public Note getByName(String name) throws NoSuchElementException {
        return noteRepo.findByNoteTitle(name).orElseThrow();
    }

    public Note addNote(Note note, String collectionName, CollectionService collectionService) {
        Collection collection = collectionService.getByName(collectionName);
        try {
            return this.addNote(note, collection);
        }
        catch (Exception e) {
            note.nextTitleNumber();
            return addNote(note, collectionName, collectionService);
        }
    }

    /**
     * Transfers the note to a specified collection
     * @param id ID of the note to be transferred
     * @param collection Destination collection
     */
    public void transferNote(Long id, Collection collection) {
        Note note = noteRepo.getNoteByNoteId(id).orElseThrow();
        note.setCollection(collection);
        noteRepo.save(note);
    }

    /**
     * Returns all notes in a specified collection
     * @param collection The collection to get the notes for
     * @return All notes belonging to the collection
     */
    public List<Note> getAllNotesForCollection(Collection collection) {
        return noteRepo.getNotesByCollection(collection);
    }
}