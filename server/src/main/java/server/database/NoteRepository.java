package server.database;

import commons.Collection;
import commons.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {
    Optional<Note> findByNoteTitle(String noteTitle); //credit to chatgpt for this one

    Optional<Note> getNoteByNoteId(Long id);

    List<Note> getNotesByCollection(Collection collection);
}