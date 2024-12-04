package commons;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
public class Note {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long noteId;
    private String noteTitle;
    private String noteText;
    @ElementCollection
    private List<String> tags;

    public Note() {}

    public Note(Long id, String noteTitle, String noteText) {
        this.noteId = id;
        this.noteTitle = noteTitle;
        this.noteText = noteText;
        this.tags = new ArrayList<>();
        tags.add("#aaa");
    }
    public Note(String noteTitle, String noteText) {
        this.noteTitle = noteTitle;
        this.noteText = noteText;
        this.tags = new ArrayList<>();
        tags.add("#aaa");
    }

    public String toString(){
        return this.noteTitle;
    }

    public String getNoteText() {
        return noteText;
    }

    public void setNoteText(String noteText) {
        this.noteText = noteText;
    }

    public String getNoteTitle() {
        return noteTitle;
    }

    public void setNoteTitle(String noteTitle) {
        this.noteTitle = noteTitle;
    }

    public Long getNoteId() {
        return noteId;
    }

    public void setNoteId(Long noteId) {
        this.noteId = noteId;
    }

    /**
     * @return the list of the tags of the note
     */
    public List<String> getTags() {
        return tags;
    }

    /**
     * @param tags list of tags to add to the note
     */
    public void setTags(List<String> tags) {
        this.tags = tags;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Note note = (Note) o;
        return Objects.equals(noteId, note.noteId) && Objects.equals(noteTitle, note.noteTitle)
                && Objects.equals(noteText, note.noteText) && Objects.equals(tags, note.tags);
    }

    @Override
    public int hashCode() {
        return Objects.hash(noteId, noteTitle, noteText,tags);
    }
}