package server.api;

import commons.Collection;
import commons.Note;
import jakarta.persistence.PostUpdate;
import org.springframework.web.bind.annotation.*;
import server.service.CollectionService;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("collections")
public class CollectionController {

    private final CollectionService collectionService;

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
     * @param collectionService The service for the connection with the repository (Auto-injected)
     */
    public CollectionController(CollectionService collectionService) {
        this.collectionService = collectionService;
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
     * Method for creating a collection
     * Be careful: not safe! Check the name before passing it
     *
     * @param name The name of the collection
     * @return The collection object
     */
    @PostMapping("/create/{name}")
    public Collection createCollection(@PathVariable("name") String name) {
        if (!collectionService.exists(name)) {
            var collection = new Collection(name);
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
     */
    public void deleteCollection(@PathVariable("name") String name) {
        try {
            collectionService.deleteByName(name);
        }
        catch (IllegalArgumentException _) {
            throw new IllegalArgumentException("No collection with this name");
        }
    }

}
