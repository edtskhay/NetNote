package client.scenes;

import client.MyFXML;
import client.MyModule;
import client.utils.MarkdownUtils;
import client.utils.ServerUtils;
import com.google.inject.Injector;
import commons.Note;
import jakarta.inject.Inject;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.concurrent.Worker;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import netscape.javascript.JSObject;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.List;

import static com.google.inject.Guice.createInjector;

public class OverviewCtrl {

    @FXML
    private TextField searchBar;
    @FXML
    private Button addBtn;
    @FXML
    private Button removeBtn;
    @FXML
    private Button reloadBtn;
    @FXML
    private TextField title;
    @FXML
    private TextArea noteContent;
    @FXML
    private Button updateNote;
    @FXML
    private WebView webView;
    @FXML
    private ListView<Note> notesList;

    private final ServerUtils server;
    private ObservableList<Note> items;

    private MainCtrl main;

    private Note currentNote; //attribute to keep track of currently selected note. s

    private static final Injector INJECTOR = createInjector(new MyModule());
    private static final MyFXML FXML = new MyFXML(INJECTOR);

    /**
     * Constructor for OverviewCtrl:
     * Injects dependency w/ Primary stage
     * @param server ServerUtils
     * @param main primary stage
     */
    @Inject
    public OverviewCtrl(ServerUtils server, MainCtrl main) {
        this.server = server;
        this.main = main;
        this.currentNote = null;
    }

    /**
     * Loads & displays notes from DB to ListView.
     */
    public void loadNotes() {
        List<Note> notes = server.getNotes();
        items = FXCollections.observableList(notes);
        notesList.setItems(items);
    }

    /**
     * Adds listener to ListView to show the info of the currently
     * selected note.
     */
    public void showNoteListener() {
        notesList.getSelectionModel().selectedItemProperty().addListener(
                new ChangeListener<Note>() {
                    @Override
                    public void changed(ObservableValue<? extends Note>
                                                observableValue, Note n, Note note) {
                        try {
                            title.setText(note.getNoteTitle());
                            noteContent.setText(note.getNoteText());
                            updateHtml();
                            currentNote = note;
                            System.out.print(currentNote);
                        }
                        catch (NullPointerException e) {}
                    }
                }
        );
    }

    /**
     * Updates the HTML displayed in the WebView control.
     */
    public void updateHtml() {
        WebEngine e = webView.getEngine();

        // TODO you can embed CSS formatting directly in the HTML or point to a local file
        // e.setUserStyleSheetLocation("file:///path/to/your/formats.css");

        String resultingHtml = MarkdownUtils.renderHtml(noteContent.getText());
        e.loadContent(resultingHtml);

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
        noteContent.setText("<h1>Test input ...</h1>\n" //
                + "<p>Clicking the 'Set Text' button sets the note"
                +" text to this html text for now.</p>\n" +
                "<p>Try it out yourself by entering some more html text below:</p>\n" +
                "<p>(It should automatically update the WebView on the right... hopefully)</p>");
        noteContent.fireEvent(
                new KeyEvent(KeyEvent.KEY_RELEASED, "", "", KeyCode.A, false, false, false, false));
        main.updatedNote();
    }

    /**
     * When add button is clicked,
     * create a new note, with default "Untitled" title.
     * We'll figure out how to rename later.
     */
    public void addNote(){
        currentNote = new Note("Untitled","");
        noteContent.setText("");
        title.setText("Untitled");
        updateHtml();
    }

    /**
     * posts the note that is worked on now to the server
     *
     */
    public void save() {
        System.out.println("saved!");
        if (currentNote ==null) return;
        currentNote.setNoteText(noteContent.getText());
        currentNote.setNoteTitle(title.getText());
        if (currentNote.getNoteTitle().strip().equals("")) {
            currentNote.setNoteTitle("Untitled");
            title.setText("Untitled"); //Make title appear as Untitled
        }
        currentNote = server.addNote(currentNote); //Now method targets currentNote
        updateHtml();
        loadNotes();
    }

    /**
     * delete currently selected note
     */
    public void delete(){
        server.deletNoteByIdx(currentNote.getNoteId());
        addNote();
        loadNotes();
        updateHtml();
    }

    /**
     * tells the autoSaver if the note should be saved now
     * @return true if this note should be saved
     */
    public boolean shouldSave(){
        return (!this.noteContent.getText().isBlank()
                &&!this.noteContent.getText().equals("Untitled"))
                ||(!this.title.getText().isBlank());
    }


}
