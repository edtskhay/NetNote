package client.scenes;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import server.Note;

public class MainScreenCrtl {
    @FXML
    private Note note;

    @FXML
    private Label text;

    @FXML
    private void update() {
        note = new Note((long)1,"a","aaaaaaaaa");
        text.setText(note.getNoteText());
    }

    public void refresh() {
    }
}
