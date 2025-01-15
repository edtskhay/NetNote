package server.api;

import commons.EmbedFile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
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
    public List<EmbedFile> getAll() {
        return fileService.getAll();
    }

    @GetMapping("collections/{collectionName}/notes/{noteTitle}/files/{filename:.+}")
    public ResponseEntity<EmbedFile> getByNote(@PathVariable String collectionName,
                                                 @PathVariable String noteTitle,
                                                 @PathVariable String filename) {
        EmbedFile file = fileService.getByNote(noteTitle, collectionName, filename);
        return ResponseEntity.ok(file);
    }

    @GetMapping("collections/{collectionName}/notes/{noteTitle}")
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

    /**
     * Deletes file with specified ID.
     * @param fileId file ID
     */
    @DeleteMapping("/delete/{fileId}")
    public void deleteFile(@PathVariable Long fileId) {
        fileService.deleteFile(fileId);
    }
}
