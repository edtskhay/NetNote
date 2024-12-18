package commons;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Collection {

    @Id
    private final String secondaryURL;
    @OneToMany
    private List<Note> notes;
    @ElementCollection
    private List<String> tags;

    /**
     * Empty collection constructor; do not use
     */
    public Collection() {
        throw new IllegalArgumentException();
    }

    /**
     * Collection constructor; name must be unique per server
     *
     * @param secondaryURL Serverside collection name
     */
    public Collection(String secondaryURL) {
        this.secondaryURL = secondaryURL;
        this.notes = new ArrayList<>();
        this.tags = new ArrayList<>();
    }

    /**
     * Getter for the URL
     *
     * @return The URL
     */
    public String getURL() {
        return this.secondaryURL;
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
