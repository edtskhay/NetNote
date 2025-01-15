package server.api;

import commons.EmbedFile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

    @GetMapping(path = { "", "/" })
    public ResponseEntity<List<EmbedFile>> getAll() {
        return ResponseEntity.ok(fileService.getAll());
    }

    /**
     * Returns a file by ID.
     * @param fileId file ID.
     * @return returns file with specified ID, or returns '404 Not Found' if file could not be found.
     */
    @GetMapping("/{fileId}")
    public ResponseEntity<EmbedFile> getById(@PathVariable Long fileId) {
        try {
            return ResponseEntity.ok(fileService.getById(fileId));
        } catch (NoSuchElementException _) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/collections/{collectionName}/notes/{noteTitle}/files/{filename:.+}")
    public ResponseEntity<EmbedFile> getByNote(@PathVariable String collectionName,
                                                 @PathVariable String noteTitle,
                                                 @PathVariable String filename) {
        EmbedFile file = fileService.getByNote(noteTitle, collectionName, filename);
        return ResponseEntity.ok(file);
    }

    @GetMapping("/collections/{collectionName}/notes/{noteTitle}")
    public ResponseEntity<List<EmbedFile>> getAllByNote(@PathVariable String collectionName,
                                                        @PathVariable String noteTitle) {
        List<EmbedFile> files = fileService.getAllByNote(noteTitle, collectionName);
        return ResponseEntity.ok(files);
    }

    @PostMapping("/add")
    public ResponseEntity<EmbedFile> addFile(@RequestBody EmbedFile file) {
        fileService.addFile(file);
        return ResponseEntity.ok(file);
    }

    @PatchMapping("/{fileId}/rename/{newName}")
    public ResponseEntity<EmbedFile> renameFile(@PathVariable Long fileId, @PathVariable String newName) {
        EmbedFile updatedFile = fileService.renameFile(fileId, newName);
        return ResponseEntity.ok(updatedFile);
    }
}
