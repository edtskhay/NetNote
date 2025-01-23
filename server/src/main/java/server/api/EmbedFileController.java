package server.api;

import commons.EmbedFile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import server.service.EmbedFileService;

import java.util.*;

@RestController
@RequestMapping("api/files")
public class EmbedFileController {

    private final EmbedFileService fileService;

    @Autowired
    public EmbedFileController(EmbedFileService fileService) {
        this.fileService = fileService;
    }

    /**
     * Returns all files in the DB (if any).
     *
     * @return list of files (if any).
     */
    @GetMapping(path = {"", "/"})
    public ResponseEntity<List<EmbedFile>> getAll() {
        return ResponseEntity.ok(fileService.getAll());
    }

    /**
     * Returns a file by ID.
     *
     * @param fileId file ID.
     * @return file with specified ID, or returns '404 Not Found' if file could not be found.
     */
    @GetMapping("/{fileId}")
    public ResponseEntity<EmbedFile> getById(@PathVariable Long fileId) {
        try {
            return ResponseEntity.ok(fileService.getById(fileId));
        } catch (NoSuchElementException _) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Returns a file specified by the name of the collection it's located in, the title of the note
     * it is connected to, and the filename.
     *
     * @param collectionName collection name
     * @param noteTitle      note title
     * @param filename       filename
     * @return file with specified variables, or returns '404 Not Found' if file could not be found.
     */
    @GetMapping("/collections/{collectionName}/notes/{noteTitle}/files/{filename:.+}")
    public ResponseEntity<EmbedFile> getByNote(@PathVariable String collectionName,
                                               @PathVariable String noteTitle,
                                               @PathVariable String filename) {
        try {
            EmbedFile file = fileService.getByNote(noteTitle, collectionName, filename);
            return ResponseEntity.ok(file);
        } catch (NoSuchElementException _) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Returns a file's byte array with HTTP content type "multipart/form-data", specified by its ID.
     *
     * @param fileId file ID
     * @return byte array of specified file
     */
    @GetMapping("/{fileId}/embed")
    public ResponseEntity<byte[]> getImageSource(@PathVariable Long fileId) {
        EmbedFile file = fileService.getById(fileId);
        return ResponseEntity.ok().contentType(MediaType.MULTIPART_FORM_DATA).body(file.getFile());
    }

    /**
     * Returns all files specified by the name of the collection they're located in, and the
     * title of the note they are connected to.
     *
     * @param collectionName name of collection
     * @param noteTitle      note title
     * @return list of files with specified variables (if any).
     */
    @GetMapping("/collections/{collectionName}/notes/{noteTitle}/files")
    public ResponseEntity<List<EmbedFile>> getAllByNote(@PathVariable String collectionName,
                                                        @PathVariable String noteTitle) {
        List<EmbedFile> files = fileService.getAllByNote(noteTitle, collectionName);
        return ResponseEntity.ok(files);
    }

    /**
     * Adds a file to the DB.
     *
     * @param file Embedded file
     * @return the newly added file
     */
    @PostMapping("/add")
    public ResponseEntity<EmbedFile> addFile(@RequestBody EmbedFile file) {
        System.out.println(file);
        try {
            EmbedFile embedFile = fileService.addFile(file);
            System.out.println(embedFile);
            return ResponseEntity.status(HttpStatus.CREATED).body(embedFile);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Renames a file with specified ID.
     *
     * @param fileId  file ID
     * @param newName new filename
     * @return file with new name
     */
    @PostMapping("/{fileId}/rename/{newName}")
    public ResponseEntity<EmbedFile> renameFile(@PathVariable Long fileId,
                                                @PathVariable String newName) {
        EmbedFile updatedFile = fileService.renameFile(fileId, newName);
        return ResponseEntity.ok(updatedFile);
    }

    /**
     * Deletes file with specified ID.
     *
     * @param fileId file ID
     */
    @DeleteMapping("/delete/{fileId}")
    public void deleteFile(@PathVariable Long fileId) {
        fileService.deleteFile(fileId);
    }
}

