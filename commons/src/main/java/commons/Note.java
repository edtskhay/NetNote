package commons;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
public class Note {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long noteId;
    @Column(unique = true)
    private String noteTitle;
    private String noteText;

    public Note() {}

    public Note(Long id, String noteTitle, String noteText) {
        this.noteId = id;
        this.noteTitle = noteTitle;
        this.noteText = noteText;
    }
    public Note(String noteTitle, String noteText) {
        this.noteTitle = noteTitle;
        this.noteText = noteText;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Note note = (Note) o;
        return Objects.equals(noteId, note.noteId) && Objects.equals(noteTitle, note.noteTitle) && Objects.equals(noteText, note.noteText);
    }

    @Override
    public int hashCode() {
        return Objects.hash(noteId, noteTitle, noteText);
    }

    /**
     * turns the number at the end of the title to the next number because there are multiple
     * notes with the same name
     */
    public void nextTitleNumber() {
        if (noteTitle.charAt(noteTitle.length() - 1) != ')') {
            noteTitle = noteTitle + "(1)";
            return;
        }
        else {
            int i = 2;
            while (Character.isDigit(noteTitle.charAt(noteTitle.length()-i))) {
                i++;
            }
            if(i==2||noteTitle.charAt(noteTitle.length()-i)!='('){
                noteTitle = noteTitle + "(1)";
                return;
            }
            else{
                String newTitle = noteTitle.substring(0, noteTitle.length()-i-1);
                int oldNumber = Integer.parseInt(
                        noteTitle.substring(noteTitle.length()-i+1, noteTitle.length()-2));
                newTitle += "(" + (oldNumber+1) + ")";
                noteTitle = newTitle;
                return;
            }
        }
    }
}