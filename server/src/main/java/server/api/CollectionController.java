package server.api;

import commons.Collection;
import commons.EmbedFile;
import commons.Note;
import jakarta.persistence.PostUpdate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import server.service.CollectionService;
import server.service.EmbedFileService;
import server.service.NoteService;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("api/collections")
public class CollectionController {

    private final CollectionService collectionService;
    private final NoteService noteService;
    private final EmbedFileService fileService;

    /**
     * Constructor for the Collection controller
     *
     * @param collectionService The service for the connection with the collections repository (Auto-injected)
     * @param noteService The service for the connection with the notes repository (Auto-injected)
     * @param fileService The service for the connection with embedded files repository (Auto-injected)
     */
    public CollectionController(CollectionService collectionService, NoteService noteService, EmbedFileService fileService) {
        this.collectionService = collectionService;
        this.noteService = noteService;
        this.fileService = fileService;
    }

    /**
     * Returns all collections in the database, intended for debugging
     * @return All collections stored
     */
    @GetMapping(path = { "", "/" })
    public List<Collection> getAll() {
        return collectionService.getAll();
    }


    /**
     * Method for checking the current collection status in a user-readable format
     *
     * @param name        The name of the collection to be checked
     * @param forCreation Indicates if the status is for creation or for existing collection info
     * @return The collection status
     */
    @GetMapping("/status/{name}")
    public ResponseEntity<String> checkCollection(@PathVariable("name") String name,
                                  @RequestParam(name = "new", required = false)
                                  boolean forCreation) {
        return ResponseEntity.ok(collectionService.checkCollection(name, forCreation));
    }

    private ResponseEntity<CollectionService.Status> getStatus(String collectionName) {
        return ResponseEntity.ok(collectionService.getStatus(collectionName));
    }

    private ResponseEntity<CollectionService.Status> getStatus(String collectionName, boolean forCreation) {
        return ResponseEntity.ok(collectionService.getStatus(collectionName, forCreation));
    }

    /**
     * Gets the collection by the specified name
     * Be careful: not safe! Check the name before passing it
     *
     * @param name The name of the collection
     * @return The collection
     */
    @GetMapping("/get/{name}")
    public ResponseEntity<Collection> getCollection(@PathVariable("name") String name) {
        try {
            return ResponseEntity.ok(collectionService.getByName(name));
        }
        catch (NoSuchElementException _) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    /**
     * given a name of collection it will return a list of all it's tags
     * @param name the name of the collaction
     * @return the tags that exist in the collection
     */
    public List<String> getTagsFromCollection(String name){
        return collectionService.getTagsFromCollection(name);
    }


    /**
     * Method for creating a collection
     * Be careful: not safe! Check the name before passing it
     *
     * @param collection The collection to be added
     * @return The collection object
     */
    @PostMapping("/add")
    public ResponseEntity<Collection> addCollection(@RequestBody Collection collection) {
        try{
            return ResponseEntity.ok(collectionService.addCollection(collection));
        }catch(IllegalArgumentException e){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
    }

    /**
     * Method for deleting a collection
     * Be careful: not safe! Check the name before passing it
     *
     * @param name The name of the collection
     * @param transferName The name of the collection to which the notes will be transferred from the deleted one
     */
    @Transactional
    @DeleteMapping("/{name}/{transferName}")
    public void deleteCollection(@PathVariable("name") String name, @PathVariable("transferName") String transferName) {
        Collection oldCollection = null;
        Collection transferCollection = null;
        try {
            oldCollection = collectionService.getByName(name);
            transferCollection = collectionService.getByName(transferName);
        }
        catch (IllegalArgumentException _) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        List<Note> notes = noteService.getAllNotesForCollection(oldCollection);
        for(Note note: notes){
            noteService.transferNote(note.getNoteId(), transferCollection);
            List<EmbedFile> files = fileService.getAllByNote(note.getNoteTitle(), oldCollection.getName());
            for(EmbedFile file: files){
                fileService.transferFile(file.getFileId(), transferCollection);
            }
        }
        collectionService.deleteByName(name);
    }

    /**
     * Changes the name of a collection
     * @param name The old name of the collection
     * @param newName The new name of the collection
     * @return The updated collection
     */
    @Transactional
    @PostMapping("/update/{name}/{newName}")
    public ResponseEntity<Collection> updateCollection(@PathVariable("name") String name, @PathVariable("newName") String newName){
        try{
            return ResponseEntity.ok(collectionService.updateCollection(name, newName));
        }catch (IllegalArgumentException _) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
    }

}
