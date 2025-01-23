package server.service;

import commons.Collection;
import commons.Note;
import org.springframework.stereotype.Service;
import server.database.CollectionRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class CollectionService {

    public enum Status {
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

    private final CollectionRepository collectionRepository;

    /**
     * The constructor for the integration of the controller and the repository
     *
     * @param collectionRepository The repository with the collections (Auto-injected)
     */
    public CollectionService(CollectionRepository collectionRepository) {
        this.collectionRepository = collectionRepository;
    }

    public String checkCollection(String name, boolean forCreation){

        return getStatus(name, forCreation).getExplanation();
    }

    public Status getStatus(String collectionName){
        return getStatus(collectionName, false);
    }

    public Status getStatus(String collectionName, boolean forCreation){
        try {
            if (this.exists(collectionName)) {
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
     * Gets the collection by name
     *
     * @param collectionName The name identifying the collection
     * @return The collection if found
     * @throws NoSuchElementException Otherwise
     */
    public Collection getByName(String collectionName) throws NoSuchElementException {
        return collectionRepository.findCollectionByName(collectionName).orElseThrow();
    }

    public Collection getByID(Long collectionID) {
        return collectionRepository.findCollectionByCollectionId(collectionID).orElseThrow();
    }

    public List<String> getTagsFromCollection(String name){
        try{
            return this.getByName(name).getTags();
        }catch(NoSuchElementException e){
            return new ArrayList<>();
        }
    }

    public void updateCollectionTags(String noteName, NoteService noteService){
        Collection collection = null;// getCollectionByNote(noteName);
        List<Note> notes = noteService.getAllNotesForCollection(collection);
        List<String> tags = new ArrayList<String>();
        for (Note note : notes) {
            for (int j = 0; j < note.getTags().size(); j++) {
                if (!tags.contains(note.getTags().get(j))) {
                    tags.add(note.getTags().get(j));
                }
            }
        }
        collection.setTags(tags);
        this.saveCollection(collection);
    }

    public Collection addCollection(Collection collection){
        if (!this.exists(collection.getName())) {
            this.saveCollection(collection);
            return collection;
        }
        else {
            throw new IllegalArgumentException("Collection with this name already exists");
        }
    }

    public Collection updateCollection(String name, String newName) throws IllegalArgumentException {
        Collection collection = null;
        try {
            collection = this.getByName(name);
        }
        catch (IllegalArgumentException _) {
            throw new IllegalArgumentException("No collection with this name");
        }
        collection.setName(newName);
        this.saveCollection(collection);
        return this.getByName(newName);
    }


    /**
     * Checks if the collection exists
     *
     * @param collectionName The name of a collection
     * @return True if exists, false otherwise
     */
    public boolean exists(String collectionName) {
        return collectionRepository.existsByName(collectionName);
    }

    /**
     * Delete the collection
     *
     * @param collectionName The name of the collection
     */
    public void deleteByName(String collectionName) {
        collectionRepository.deleteByName(collectionName);
    }

    /**
     * Saves a collection to the repository
     *
     * @param collection The collection to be saved
     */
    public void saveCollection(Collection collection) {
        collectionRepository.save(collection);
    }

    /**
     * Returns all collections stored
     *
     * @return All collections in the database
     */
    public List<Collection> getAll() {
        return collectionRepository.findAll();
    }

}
