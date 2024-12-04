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
import javafx.scene.control.TextField;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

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
    @FXML
    private ChoiceBox<String> searchConfigBox;
    @FXML
    private Button clearSearchButton;
    @FXML
    private TextField tags;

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
        IndexRange titleSelection=title.getSelection();
        IndexRange noteContentSelection=noteContent.getSelection();
        IndexRange tagsSelection=tags.getSelection();
        List<Note> notes = server.getNotes();
        items = FXCollections.observableList(notes);
        notesList.setItems(items);
        clearSearchBar();
        if (0!=titleSelection.getEnd())
            title.selectRange(titleSelection.getStart(),titleSelection.getEnd());
        if (0!=noteContentSelection.getEnd())
            noteContent.selectRange(noteContentSelection.getStart(),noteContentSelection.getEnd());
        if (0!=tagsSelection.getEnd())
            tags.selectRange(tagsSelection.getStart(),tagsSelection.getEnd());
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
                            tags.setText(listToTags(note.getTags()));
                            updateHtml();
                            currentNote = note;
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
        save();
        notesList.getSelectionModel().select(currentNote);

    }

    /**
     * posts the note that is worked on now to the server
     *
     */
    public void save() {
        if (currentNote ==null) return;
        currentNote.setNoteText(noteContent.getText());
        currentNote.setNoteTitle(title.getText());
        currentNote.setTags(tagsToList(tags.getText()));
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
        currentNote = null;
        noteContent.setText("");
        title.setText("");
        loadNotes();
        updateHtml();
        notesList.getSelectionModel().select(currentNote);
    }

    /**
     * Upon launch,
     * first note in listView is selected in order to prevent empty saves to no selected note.
     */
    public void setDefaultSelect(){
        notesList.getSelectionModel().select(0);
    }

    /**
     * Clears any text in searchBar upon call.
     */
    public void clearSearchBar(){
        searchBar.clear();
    }

    /**
     * Sets up for possibel input from user in searchBar
     */
    public void searchSetup(){
        items = FXCollections.observableList(searchNotes(server.getNotes(),
                searchBar.getText(), searchConfigBox.getValue()));
        notesList.setItems(items);
    }

    /**
     * Perform filter based on any keyboard change on db listview.
     * @param notes the list of notes to be filtered.
     * @param text the keyword in the search bar.
     * @param configString choiceBox input
     * @return filtered list of notes.
     */
    public List<Note> searchNotes(List<Note> notes, String text, String configString){
        List<Note> filteredList = new ArrayList<Note>();

        switch(configString){
            case "Search titles & content":
                filteredList = notes.stream()
                        .filter(n ->
                                n.getNoteTitle().toLowerCase().contains(text.toLowerCase()) ||
                                        n.getNoteText().toLowerCase()
                                                .contains(text.toLowerCase())).toList();
                break;

            case "Search titles only":
                filteredList = notes.stream()
                        .filter(n ->
                                n.getNoteTitle().toLowerCase()
                                        .contains(text.toLowerCase())).toList();

                break;

            case "Search contents only":
                filteredList = notes.stream()
                        .filter(n ->
                                n.getNoteText().toLowerCase()
                                        .contains(text.toLowerCase())).toList();
                break;

            default:
                System.out.println("SearchConfig messed up.");
        }
        return filteredList;
    }

    /**
     * Listener for any input changes in text field of search bar.
     */
    public void searchBarListener(){
        searchBar.textProperty()
                .addListener((observable, oldValue, newValue) -> {
                    System.out.println("searchBar changed from " + oldValue + " to " + newValue);
                });
    }

    /**
     * Sets up the choiceBox for search to contain the required choices
     */
    public void setupSearchConfig(){
        String[] searchConfig = {"Search titles & content",
                                    "Search titles only",
                                    "Search contents only"};

        searchConfigBox.setValue("Search titles & content");
        searchConfigBox.getItems().addAll(searchConfig);
    }

    /**
     * Listener for any changes made to the selection of search Config.
     */
    public void searchConfigBoxListener(){
        searchConfigBox.valueProperty().addListener((observable, oldValue, newValue) -> {
            if(newValue != null) {
                System.out.println("Choice changed from '" + oldValue + "' to '" + newValue + "'");
            }
        });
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

    /**
     * takes a String of tags for example
     * #cool#stuff#coolstuff
     * and turns it to a list
     * @param tags the string of tags
     * @return the tags in a list form
     */
    public static List<String> tagsToList(String tags){
        ArrayList<String> result = new ArrayList<>();
        Scanner s = new Scanner(tags);
        s.useDelimiter("#");
        while (s.hasNext()) {
            result.add(s.next());
        }
        return result;
    }

    /**
     * take a list of tags and return them as a string
     * @param tags a list of tags
     * @return a string like #tag1#tag2...
     */
    public static String listToTags(List<String> tags){
        String result = "";
        for (int i = 0; i < tags.size(); i++) {
            result += "#"+tags.get(i);
        }
        return result+"#";
    }


}
