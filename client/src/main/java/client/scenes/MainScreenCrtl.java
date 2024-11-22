package client.scenes;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
//import commons.Note;

public class MainScreenCrtl {
    //@FXML
    //private Note note=new Note((long)1,"try to change it","write something");;

    @FXML
    private TextField noteText;

    @FXML
    private TextField title;

    /**
     * this functions load text from the note into the screen
     *
     */
    public void load() {
//        noteText.setText(note.getNoteText());
//        title.setText(note.getNoteTitle());
    }

    /**
     * this function saves a note user wrote
     */
    public void save() {
//        note.setNoteTitle(title.getText());
//        note.setNoteText(noteText.getText());
    }
}
