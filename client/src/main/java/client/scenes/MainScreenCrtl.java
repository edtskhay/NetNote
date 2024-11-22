package client.scenes;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import server.Note;

public class MainScreenCrtl {
    @FXML
    private Note note=new Note((long)1,"try to change it","write something");;

    @FXML
    private TextField noteText;

    @FXML
    private TextField title;

    public void load(ActionEvent actionEvent) {
        noteText.setText(note.getNoteText());
        title.setText(note.getNoteTitle());
    }

    public void save(ActionEvent actionEvent) {
        note.setNoteTitle(title.getText());
        note.setNoteText(noteText.getText());
    }
}
