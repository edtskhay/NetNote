package client.scenes;

import client.MyFXML;
import client.MyModule;
import client.utils.ServerUtils;
import com.google.inject.Injector;
import commons.Note;
import jakarta.inject.Inject;
import javafx.concurrent.Worker;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import netscape.javascript.JSObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import static com.google.inject.Guice.createInjector;

public class OverviewCtrl {

    @FXML
    private Label windowLabel;
    @FXML
    private TextField searchBar;
    @FXML
    private Button addBtn;
    @FXML
    private Button removeBtn;
    @FXML
    private Button reloadBtn;
    @FXML
    private TextArea title;
    @FXML
    private TextArea textArea;
    @FXML
    private Button updateNote;
    @FXML
    private WebView webView;

    private Note note;

    private MainOverviewCtrl main;

    private static final Injector INJECTOR = createInjector(new MyModule());
    private static final MyFXML FXML = new MyFXML(INJECTOR);

    /**
     * Constructor for OverviewCtrl:
     * Injects dependency w/ Primary stage
     * @param main primary stage
     */
    @Inject
    public OverviewCtrl(MainOverviewCtrl main) {
        this.main = main;
    }

    /**
     * Updates the HTML displayed in the WebView control.
     * (This was copied from the sample WebView project given to us on Brightspace, so
     * I have no idea how this actually works. -Alessia)
     */
    public void updateHtml() {
        WebEngine e = webView.getEngine();

        // you can embed CSS formatting directly in the HTML or point to a local file
        // e.setUserStyleSheetLocation("file:///path/to/your/formats.css");

        String curText = textArea.getText();
        e.loadContent(curText);

        // wait for the page loading to complete
        e.getLoadWorker().stateProperty().addListener((obs, oldState, newState) -> {
            if (newState == Worker.State.SUCCEEDED) {
                JSObject window = (JSObject) e.executeScript("window");
                // make `this` available in JS with the name `ctrl`
                window.setMember("ctrl", this);
            }
        });
    }

    /**
     * When 'Set Text' button is clicked:
     * Updates the TextArea field with a test input.
     * (For testing purposes; this can be edited/removed later.)
     */
    public void updateClicked() {
        textArea.setText("<h1>Test input ...</h1>\n" //
                + "<p>Clicking the 'Set Text' button sets the note text to this html text for now.</p>\n" +
                "<p>Try it out yourself by entering some more html text below:</p>\n" +
                "<p>(It should automatically update the WebView on the right... hopefully)</p>");
        textArea.fireEvent(new KeyEvent(KeyEvent.KEY_RELEASED, "", "", KeyCode.A, false, false, false, false));
        main.updatedNote();
    }

    /**
     * When add button is clicked,
     * create a new note, with default "Untitled" title.
     * We'll figure out how to rename later.
     */
    public void getNotes() throws URISyntaxException, IOException {
//        ServerUtils serverUtils = INJECTOR.getInstance(ServerUtils.class);
//        serverUtils.getNotesHardWay();
        note = new Note("","");
        textArea.setText("");
        title.setText("");
    }


    /**
     * posts the note that is worked on now to the server
     *
     */
    public void save() {
        if (note==null) return;
        ServerUtils serverUtils = INJECTOR.getInstance(ServerUtils.class);
        note.setNoteText(textArea.getText());
        note.setNoteTitle(title.getText());
        if (note.getNoteTitle().strip().equals("")) {
         note.setNoteTitle("Untitled");
        }
        note=serverUtils.addNote(note);
    }
}
