package server.database;

import commons.EmbedFile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmbedFileRepository extends JpaRepository<EmbedFile, Long> {
    Optional<EmbedFile> getByNoteNoteTitleAndCollectionNameAndFileName(
            String noteTitle, String collectionName, String fileName);
    List<EmbedFile> getFilesByNoteNoteTitleAndCollectionName(String noteTitle, String collectionName);
    void deleteAllByNoteNoteId(Long noteId);
}
