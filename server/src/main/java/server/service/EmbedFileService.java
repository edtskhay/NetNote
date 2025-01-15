package server.service;

import commons.Collection;
import commons.EmbedFile;
import commons.Note;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import server.database.EmbedFileRepository;
import java.util.*;

@Service
public class EmbedFileService {

    @Autowired
    EmbedFileRepository fileRepo;

    public List<EmbedFile> getAll() {
        return fileRepo.findAll();
    }

    public EmbedFile getById(Long id) throws NoSuchElementException {
        return fileRepo.findById(id).orElseThrow();
    }

    public EmbedFile getByNote(String noteTitle, String collectionName, String filename)
            throws NoSuchElementException {
        return fileRepo.getByNoteNoteTitleAndCollectionNameAndFileName(
                noteTitle, collectionName, filename).orElseThrow();
    }

    public List<EmbedFile> getAllByNote(String noteTitle, String collectionName) {
        return fileRepo.getFilesByNoteNoteTitleAndCollectionName(noteTitle, collectionName);
    }

    public void addFile(EmbedFile file) {
        fileRepo.save(file);
    }

    /**
     * Deletes file with specified ID.
     * @param fileId file ID
     */
    public void deleteFile(Long fileId) { fileRepo.deleteById(fileId); }

    /**
     * Deletes all files attached to note with specified ID.
     * @param noteId note ID
     */
    @Transactional
    public void deleteAllByNoteId(Long noteId) {
        fileRepo.deleteAllByNoteNoteId(noteId);
    }
}
