package server.api;

import commons.Collection;
import commons.Note;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;
import server.database.NoteRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;

public class TestNoteRepository implements NoteRepository {

    private final List<Note> notes = new ArrayList<>();

    /**
     * Initialize notes list with test notes.
     */
    public void setup() {
        notes.add(new Note(1L, "Untitled", "text"));
        notes.add(new Note(2L, "New note", "text2"));
        notes.add(new Note(3L, "Another note", "text3"));
    }

    /**
     * @return notes
     */
    public List<Note> getNotes() { return notes; }

    @Override
    public Optional<Note> findByNoteTitle(String noteTitle) {
        return notes.stream().filter(n -> n.getNoteTitle().equals(noteTitle)).findFirst();
    }

    @Override
    public Optional<Note> getNoteByNoteId(Long id) {
        return notes.stream().filter(n -> Objects.equals(n.getNoteId(), id)).findFirst();
    }

    @Override
    public List<Note> getNotesByCollection(Collection collection) {
        return notes.stream().filter(n -> n.getCollection().equals(collection)).toList();
    }

    @Override
    public void flush() {

    }

    @Override
    public <S extends Note> S saveAndFlush(S entity) {
        return null;
    }

    @Override
    public <S extends Note> List<S> saveAllAndFlush(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public void deleteAllInBatch(Iterable<Note> entities) {

    }

    @Override
    public void deleteAllByIdInBatch(Iterable<Long> longs) {

    }

    @Override
    public void deleteAllInBatch() {

    }

    @Override
    public Note getOne(Long aLong) {
        return null;
    }

    @Override
    public Note getById(Long aLong) {
        var note = notes.stream().filter(n -> Objects.equals(n.getNoteId(), aLong)).findFirst();
        return note.orElse(null);
    }

    @Override
    public Note getReferenceById(Long aLong) {
        return null;
    }

    @Override
    public <S extends Note> Optional<S> findOne(Example<S> example) {
        return Optional.empty();
    }

    @Override
    public <S extends Note> List<S> findAll(Example<S> example) {
        return List.of();
    }

    @Override
    public <S extends Note> List<S> findAll(Example<S> example, Sort sort) {
        return List.of();
    }

    @Override
    public <S extends Note> Page<S> findAll(Example<S> example, Pageable pageable) {
        return null;
    }

    @Override
    public <S extends Note> long count(Example<S> example) {
        return 0;
    }

    @Override
    public <S extends Note> boolean exists(Example<S> example) {
        return false;
    }

    @Override
    public <S extends Note, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {
        return null;
    }

    @Override
    public <S extends Note> S save(S entity) {
        Long id = entity.getNoteId();
        Optional<Note> oldNote = notes.stream().filter(n -> Objects.equals(n.getNoteId(), id)).findFirst();
        if (oldNote.isPresent()) {
            int index = notes.indexOf(oldNote.get());
            notes.set(index, entity);
            return entity;
        }
        return null;
    }

    @Override
    public <S extends Note> List<S> saveAll(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public Optional<Note> findById(Long aLong) {
        return notes.stream().filter(n -> Objects.equals(n.getNoteId(), aLong)).findFirst();
    }

    @Override
    public boolean existsById(Long aLong) {
        return false;
    }

    @Override
    public List<Note> findAll() {
        return notes;
    }

    @Override
    public List<Note> findAllById(Iterable<Long> longs) {
        return List.of();
    }

    @Override
    public long count() {
        return 0;
    }

    @Override
    public void deleteById(Long aLong) {
        Note note = getById(aLong);
        notes.remove(note);
    }

    @Override
    public void delete(Note entity) {
        notes.remove(entity);
    }

    @Override
    public void deleteAllById(Iterable<? extends Long> longs) {

    }

    @Override
    public void deleteAll(Iterable<? extends Note> entities) {

    }

    @Override
    public void deleteAll() {

    }

    @Override
    public List<Note> findAll(Sort sort) {
        return List.of();
    }

    @Override
    public Page<Note> findAll(Pageable pageable) {
        return null;
    }
}
