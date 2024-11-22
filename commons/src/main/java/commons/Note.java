package commons;


public class Note {

    private Long id;

    private String noteTitle;
    private String noteText;

    /**
     * Constructor for Note class
     * @param id
     * @param noteTitle
     * @param noteText
     */
    public Note(Long id, String noteTitle, String noteText) {
        this.id = id;
        this.noteTitle = noteTitle;
        this.noteText = noteText;
    }

    /**
     * Getter for Id
     * @return
     */
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNoteTitle() {
        return noteTitle;
    }

    public void setNoteTitle(String noteTitle) {
        this.noteTitle = noteTitle;
    }

    public String getNoteText() {
        return noteText;
    }

    public void setNoteText(String noteText) {
        this.noteText = noteText;
    }
}