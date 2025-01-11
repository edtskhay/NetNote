package commons;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Collection {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long collectionId;
    @Column(unique = true)
    private String name;
    @ElementCollection
    private List<String> tags;

    /**
     * Empty collection constructor; do not use
     */
    public Collection() {}

    /**
     * Collection constructor; name must be unique per server
     *
     * @param name Collection name
     */
    public Collection(String name) {
        this.name = name;
        this.tags = new ArrayList<>();
    }

    /**
     * Getter for the URL
     *
     * @return The URL
     */
    public String getName() {
        return this.name;
    }

    /**
     * standart get
     * @return the list of tags
     */
    public List<String> getTags() {
        return tags;
    }

    /**
     * standart set
     * @param tags list of tags to store
     */
    public void setTags(List<String> tags) {
        this.tags=tags;
    }
}
