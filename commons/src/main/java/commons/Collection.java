package commons;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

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

    public Long getCollectionId() { return collectionId; }

    public void setCollectionId(Long id) { collectionId = id; }

    /**
     * Getter for the URL
     *
     * @return The URL
     */
    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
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

    public String toString(){
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Collection that = (Collection) o;
        return Objects.equals(collectionId, that.collectionId) && Objects.equals(name, that.name) && Objects.equals(tags, that.tags);
    }

    @Override
    public int hashCode() {
        return Objects.hash(collectionId, name, tags);
    }
}
