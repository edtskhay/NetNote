package server.api;

import commons.Collection;
import commons.EmbedFile;
import commons.Note;
import jakarta.persistence.PostUpdate;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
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

    private enum Status {
        EXISTS("The collection exists"),
        NOT_FOUND("There is no collection with such identifier"),
        DUPLICATE("There is already a collection with this identifier"),
        TO_CREATE("The collection will be created"),
        ERROR("An internal error has occurred");

        private final String explanation;

        Status(String explanation) {
            this.explanation = explanation;
        }

        public String getExplanation() {
            return this.explanation;
        }
    }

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
    public String checkCollection(@PathVariable("name") String name,
                                  @RequestParam(name = "new", required = false)
                                  boolean forCreation) {
        return getStatus(name, forCreation).getExplanation();
    }

    private Status getStatus(String collectionName) {
        return getStatus(collectionName, false);
    }

    private Status getStatus(String collectionName, boolean forCreation) {
        try {
            if (collectionService.exists(collectionName)) {
                if (!forCreation) {
                    return Status.EXISTS;
                }
                else {
                    return Status.DUPLICATE;
                }
            }
            else {
                if (!forCreation) {
                    return Status.NOT_FOUND;
                }
                else {
                    return Status.TO_CREATE;
                }
            }
        }
        catch (Exception _) {
            return Status.ERROR;
        }
    }

    /**
     * Gets the collection by the specified name
     * Be careful: not safe! Check the name before passing it
     *
     * @param name The name of the collection
     * @return The collection
     */
    @GetMapping("/get/{name}")
    public Collection getCollection(@PathVariable("name") String name) {
        try {
            return collectionService.getByName(name);
        }
        catch (NoSuchElementException _) {
            throw new IllegalArgumentException("No collection with this name");
        }
    }

    /**
     * given a name of collection it will return a list of all it's tags
     * @param name the name of the collaction
     * @return the tags that exist in the collection
     */
    public List<String> getTagsFromCollection(String name){
        return getCollection(name).getTags();
    }

    /**
     * this method cheak the tags in every single note
     * it makes sure all the tags are stored once in the collaction's list
     * @param noteName
     */
    @PostMapping("/update/{name}")
    public void updateCollectionTags(@PathVariable("name") String noteName){
        Collection collection = null;// getCollectionByNote(noteName);
        List<Note> notes = noteService.getAllNotesForCollection(collection);
        List<String> tags = new ArrayList<String>();
        for (int i = 0; i < notes.size(); i++) {
            for (int j = 0; j < notes.get(i).getTags().size(); j++) {
                if (!tags.contains(notes.get(i).getTags().get(j))) {
                    tags.add(notes.get(i).getTags().get(j));
                }
            }
        }
        collection.setTags(tags);
        collectionService.saveCollection(collection);
    }


    /**
     * Method for creating a collection
     * Be careful: not safe! Check the name before passing it
     *
     * @param collection The collection to be added
     * @return The collection object
     */
    @PostMapping("/add")
    public Collection addCollection(@RequestBody Collection collection) {
        if (!collectionService.exists(collection.getName())) {
            collectionService.saveCollection(collection);
            return collection;
        }
        else {
            throw new IllegalArgumentException("Collection with this name already exists");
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
            throw new IllegalArgumentException("No collection with this name");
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
    public Collection updateCollection(@PathVariable("name") String name, @PathVariable("newName") String newName){
        Collection collection = null;
        try {
            collection = collectionService.getByName(name);
        }
        catch (IllegalArgumentException _) {
            throw new IllegalArgumentException("No collection with this name");
        }
        collection.setName(newName);
        collectionService.saveCollection(collection);
        return collectionService.getByName(newName);
    }

}
