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
    @OneToMany(mappedBy = "collection")
    private List<Note> notes;
    @ElementCollection
    private List<String> tags;
    private boolean isDefault;

    /**
     * Empty collection constructor; do not use
     */
    public Collection() {
        throw new IllegalArgumentException();
    }

    /**
     * Collection constructor; name must be unique per server
     *
     * @param name Collection name
     */
    public Collection(String name) {
        this.name = name;
        this.notes = new ArrayList<>();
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
     * Getter for notes
     *
     * @return notes
     */
    public List<Note> getNotes() {
        return notes;
    }

    /**
     * Adds note to the collection
     *
     * @param note The note to be added
     */
    public void addNote(Note note) {
        this.notes.add(note);
    }

    /**
     * Deletes the note from the collection
     *
     * @param note The note to be deleted
     */
    public void deleteNote(Note note) {
        this.notes.remove(note);
    }

    public boolean isDefault(){
        return isDefault;
    }

    public void setDefault(boolean isDefault){
        this.isDefault = isDefault;
    }

    /**
     * If the collection has the note, it gets removed;
     * otherwise, the note id added to the collection
     *
     * @param note The note
     */
    public void moveNote(Note note) {
        if (this.notes.contains(note)) {
            this.deleteNote(note);
        }
        else {
            this.addNote(note);
        }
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
