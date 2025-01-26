package server.service;

import commons.Collection;
import commons.EmbedFile;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import server.database.EmbedFileRepository;


import commons.Collection;
import java.util.*;
import java.util.regex.Pattern;

@Service
public class EmbedFileService {

    @Autowired
    private EmbedFileRepository fileRepo;

    /**
     * Constructor for EmbedFileService (for testing purposes only).
     *
     * @param fileRepo file repository
     */
    public EmbedFileService(EmbedFileRepository fileRepo) {
        this.fileRepo = fileRepo;
    }

    /**
     * Returns all files in the DB (if any).
     *
     * @return list of files (if any).
     */
    public List<EmbedFile> getAll() {
        return fileRepo.findAll();
    }

    /**
     * Returns a file by ID.
     *
     * @param id file ID.
     * @return file with specified ID
     * @throws NoSuchElementException if file could not be found.
     */
    public EmbedFile getById(Long id) throws NoSuchElementException {
        return fileRepo.findById(id).orElseThrow();
    }

    /**
     * Returns a file specified by the name of the collection it's located in, the title of the note
     * it is connected to, and the filename.
     *
     * @param collectionName collection name
     * @param noteTitle      note title
     * @param filename       filename
     * @return file with specified variables
     * @throws NoSuchElementException if file could not be found.
     */
    public EmbedFile getByNote(String noteTitle, String collectionName, String filename)
        throws NoSuchElementException {
        return fileRepo.getByNoteNoteTitleAndCollectionNameAndFileName(
            noteTitle, collectionName, filename).orElseThrow();
    }

    /**
     * Returns all files specified by the name of the collection they're located in, and the
     * title of the note they are connected to.
     *
     * @param collectionName name of collection
     * @param noteTitle      note title
     * @return list of files with specified variables (if any).
     */
    public List<EmbedFile> getAllByNote(String noteTitle, String collectionName) {
        return fileRepo.getFilesByNoteNoteTitleAndCollectionName(noteTitle, collectionName);
    }

    /**
     * Saves file to the DB.
     *
     * @param file file
     * @return the file
     */
    public EmbedFile addFile(EmbedFile file) {
        return fileRepo.save(file);
    }

    /**
     * Deletes file with specified ID.
     *
     * @param fileId file ID
     */
    public void deleteFile(Long fileId) {
        fileRepo.deleteById(fileId);
    }

    /**
     * Deletes all files attached to note with specified ID.
     *
     * @param noteId note ID
     */
    @Transactional
    public void deleteAllByNoteId(Long noteId) {
        fileRepo.deleteAllByNoteNoteId(noteId);
    }

    /**
     * Renames a file with specified ID.
     *
     * @param fileId  file ID
     * @param newName new filename
     * @return file with new name
     * @throws NoSuchElementException if file could not be found with inputted fileID.
     */
    public EmbedFile renameFile(Long fileId, String newName) throws NoSuchElementException {
        EmbedFile file = fileRepo.findById(fileId).orElseThrow();
        var m = Pattern.compile("\\.(?:.(?!\\.))+$").matcher(file.getFileName());
        String fileType = "";
        if (m.find()) {
            fileType = m.group(0);
        }
        file.setFileName(newName + fileType);
        fileRepo.save(file);
        return file;
    }

    /**
     * Transfers a file to a different collection
     * @param fileId The id of the file to be transferred
     * @param target The collection to transfer the file to
     */
    public void transferFile(Long fileId, Collection target) {
        System.out.println("Changing the collection of the file with id " + fileId + " to " + target);
        EmbedFile file = getById(fileId);
        file.setCollection(target);
        fileRepo.save(file);
    }
}
