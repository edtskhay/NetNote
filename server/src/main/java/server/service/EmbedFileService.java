package server.service;

import commons.Collection;
import commons.EmbedFile;
import commons.Note;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import server.database.EmbedFileRepository;

import java.io.File;
import java.util.*;
import java.util.regex.Pattern;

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
     * @param fileId file ID
     * @param newName new file name
     * @return file with new name
     * @throws NoSuchElementException exception thrown if file can't be found with inputted fileID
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
}
