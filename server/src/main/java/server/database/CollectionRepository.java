package server.database;

import commons.Collection;
import commons.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CollectionRepository extends JpaRepository<Collection, String> {
    void removeByNotes(List<Note> notes);
    Optional<Collection> findCollectionByCollectionId(Long id);
    Optional<Collection> findCollectionByName(String name);
    void deleteByName(String name);
    boolean existsByName(String name);
}
