package server.service;

import commons.Collection;
import org.springframework.stereotype.Service;
import server.database.CollectionRepository;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class CollectionService {

    private final CollectionRepository collectionRepository;

    /**
     * The constructor for the integration of the controller and the repository
     *
     * @param collectionRepository The repository with the collections (Auto-injected)
     */
    public CollectionService(CollectionRepository collectionRepository) {
        this.collectionRepository = collectionRepository;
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

    /**
     * Checks if the collection exists
     *
     * @param collectionName The name of a collection
     * @return True if exists, false otherwise
     */
    public boolean exists(String collectionName) {
        return collectionRepository.existsById(collectionName);
    }

    /**
     * Delete the collection
     *
     * @param collectionName The name of the collection
     */
    public void deleteByName(String collectionName) {
        collectionRepository.deleteById(collectionName);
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

    public Collection getDefault() {
        return collectionRepository.findCollectionByDefault(true).orElseThrow();
    }

}
