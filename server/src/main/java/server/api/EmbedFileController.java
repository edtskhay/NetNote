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
        // Note: I tried testing this out, but kept getting an error related to the dependencies between
        // EmbedFile and Collection, saying that the collection needs to be saved to the DB before
        // saving the file to the DB. (The exact error was: Not-null property references a transient value
        // - transient instance must be saved before current operation).
        // Perhaps it's because, for some reason, any collection received from the DB has a null ID, which
        // I don't think is supposed to happen(?).
        fileService.addFile(file);
        return ResponseEntity.ok(file);
    }
}
