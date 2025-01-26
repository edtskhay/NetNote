package client.scenes;

import client.*;
import client.objects.Config;
import client.objects.LanguageItem;
import client.utils.*;
import commons.Collection;
import commons.EmbedFile;
import commons.Note;
import jakarta.inject.Inject;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.concurrent.Worker;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.util.Duration;
import netscape.javascript.JSObject;
import org.controlsfx.control.Notifications;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileTime;
import java.util.*;

public class OverviewCtrl {

    private final ServerUtils server;
    private final LanguageUtils language;
    private final ConfigUtils configUtils;
    private final MarkdownUtils markdownUtils;
    private final TagUtils tagUtils = new TagUtils();
    private final NotesUtils notesUtils = new NotesUtils();
    private final MainCtrl main;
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
    private WebView webView;
    @FXML
    private ListView<Note> notesList;
    @FXML
    private ChoiceBox<String> searchConfigBox;
    @FXML
    private FlowPane filePane;
    @FXML
    private ScrollPane imagePool;
    @FXML
    private Button uploadButton;
    @FXML
    private Label noNoteSelected;
    @FXML
    private Label emptyNotes;
    @FXML
    private Label addNotePrompt;
    @FXML
    private Label noNotePrompt;
    @FXML
    private ComboBox<LanguageItem> languageSelect;
    @FXML
    private Button clearTags;
    @FXML
    private ComboBox<String> collectionsBox;
    @FXML
    private ListView<CheckBox> tagsBox;
    @FXML
    private Label currentNoteCollection;
    @FXML
    private StackPane notePane;
    @FXML
    private AnchorPane editingArea;

    private ObservableList<Note> items;
    private boolean titleTyped;
    private boolean contentTyped;
    private boolean tagTyped;
    private Note currentNote; // Attribute to keep track of the currently selected note.
    private Config config;
    private TextInputControl lastClickedText;

    private int highlightStart;
    private int highlightEnd;

    private boolean titleEditing;

    private int previousIndex;
    private String previousText = "";
    private boolean fileAlter = false;

    private ArrayList<EmbedFile> currentFiles;

    private boolean collectionSwapped;

    /**
     * Constructor for OverviewCtrl:
     * Injects dependency w/ Primary stage
     *
     * @param languageUtils languageUtils
     * @param server        ServerUtils
     * @param configUtils ConfigUtils
     * @param markdownUtils MarkdownUtils
     * @param main          primary stage
     */
    @Inject
    public OverviewCtrl(LanguageUtils languageUtils, ServerUtils server, ConfigUtils configUtils,
                        MarkdownUtils markdownUtils, MainCtrl main) {
        this.server = server;
        this.language = languageUtils;
        this.configUtils = configUtils;
        this.markdownUtils = markdownUtils;
        this.main = main;
        this.currentNote = null;
        this.currentFiles = null;
        this.lastClickedText = null;
    }

    //region Setup

    /**
     * Sets up any necessary listeners or other configurations.
     */
    public void setup() {
        previousIndex = -1;
        titleEditing = false;

        config = configUtils.readConfig();
        this.language.swapLanguage(config.getLanguage());

        loadNotes();
        showNoteListener();
        searchBarListener();
        setupSearchConfig();
        titleListener();
        searchConfigBoxListener();
        swapLanguageListener();
        setupCollectionsSelect();
        setupLanguageSelect();
        collectionsSelectListener();
        updateTagList();
        searchSetup();
        setDefaultSelect();
        setEditingArea();
        setupNotePrompts();

        if (server.getCollections().isEmpty()) {
            createDefaultCollection();
        }
    }

    private void setupNotePrompts() {
        addNotePrompt.setWrapText(true);
        noNotePrompt.setWrapText(true);
        noNotePrompt.prefWidthProperty().bind(editingArea.prefWidthProperty());
        addNotePrompt.prefWidthProperty().bind(editingArea.prefWidthProperty());
        noNotePrompt.prefHeightProperty().bind(editingArea.prefHeightProperty());
        addNotePrompt.prefHeightProperty().bind(editingArea.prefHeightProperty());
        notePane.prefWidthProperty().bind(editingArea.widthProperty());
        notePane.prefHeightProperty().bind(editingArea.heightProperty());
    }

    private void toggleEditing(boolean visible) {
        noteContent.setVisible(visible);
        uploadButton.setVisible(visible);
        title.setVisible(visible);
        filePane.setVisible(visible);
        currentNoteCollection.setVisible(visible);
    }

    private void setEditingArea() {
        boolean emptyCollection = getNotesInCollection().isEmpty();
        boolean noSelection = (notesList.getSelectionModel().isEmpty());

        displayAddRequest(emptyCollection);
        displaySelectRequest(emptyCollection, noSelection);
    }

    private void displaySelectRequest(boolean emptyCollection, boolean noSelection) {
        toggleEditing(!emptyCollection);
        if (!emptyCollection) {
            toggleEditing(!noSelection);
            noNotePrompt.setVisible(noSelection);

        } else {
            noNotePrompt.setVisible(false);
        }
    }

    private void displayAddRequest(boolean emptyCollection) {
        toggleEditing(!emptyCollection);
        addNotePrompt.setVisible(emptyCollection);
    }

    //endregion

    //region Notes

    /**
     * Loads & displays all notes from DB to ListView.
     */
    public void loadNotes() {
        List<Note> notes = getNotesInCollection();
        items = FXCollections.observableList(notes);
        notesList.setItems(items);
        setEditingArea();
        updateTagList();
    }

    /**
     * Used by reload button.
     */
    public void reloadNotes() {
        if (server.isServerAvailable()) {
            loadNotes();
            clearTags();
            clearSearchBar();

            Notifications notificationBuilder = Notifications.create();
            notificationBuilder.title(language.getBundle().getString("notif.reload"));
            notificationBuilder.graphic(null);
            notificationBuilder.hideAfter(Duration.seconds(1.75));
            notificationBuilder.position(Pos.BOTTOM_RIGHT);
            notificationBuilder.owner(main.getPrimaryStage());
            notificationBuilder.show();
        } else {
            showServerAlert();
        }
    }

    /**
     * Adds listener to ListView to show the info of the currently
     * selected note.
     */
    private void showNoteListener() {
        notesList.getSelectionModel().selectedItemProperty().addListener((observableValue, n, note) -> {
            try {
                int newIndex = notesList.getSelectionModel().getSelectedIndex();
                currentNote = note;

                if ((newIndex != -1 && newIndex != previousIndex) || collectionSwapped) {
                    collectionSwapped = false;
                    previousIndex = newIndex;
                    setTextFields(note);
                    fetchFiles();
                }

                updateHtml();
                currentNoteCollection.setText(config.getCollectionClientName(currentNote.getCollection()));
                updateTagList();
                setEditingArea();

            } catch (NullPointerException _) {
            }
        });
    }

    /**
     * Selects the next note in the list (if any).
     */
    public void goToNextNote() {
        int index = notesList.getSelectionModel().getSelectedIndex();
        int lastIndex = notesList.getItems().indexOf(notesList.getItems().getLast());
        if (index == -1 && !notesList.getItems().isEmpty()) {
            notesList.getSelectionModel().selectFirst();
        } else if (index != lastIndex) {
            notesList.getSelectionModel().selectNext();
        }
    }

    /**
     * Selects the previous note in the list (if any).
     */
    public void goToPreviousNote() {
        int index = notesList.getSelectionModel().getSelectedIndex();
        if (index == -1 && !notesList.getItems().isEmpty()) {
            notesList.getSelectionModel().selectFirst();
        } else if (index != 0) {
            notesList.getSelectionModel().selectPrevious();
        }
    }

    /**
     * When add button is clicked,
     * create a new note, with default "Untitled" title.
     * We'll figure out how to rename later.
     */
    public void addNote() {
        currentNote = new Note("Untitled", "");
        currentNote.setCollection(config.findDefaultCollection());
        currentNoteCollection.setText(config.getCollectionClientName(currentNote.getCollection()));
        noteContent.setText("");
        title.setText("Untitled");

        save();
        clearSearchBar();
        filePane.getChildren().clear();
        loadNotes();
        notesList.requestFocus();
        notesList.getSelectionModel().selectLast();

        Notifications notificationBuilder = Notifications.create();
        notificationBuilder.title(language.getBundle().getString("notif.added"));
        notificationBuilder.graphic(null);
        notificationBuilder.hideAfter(Duration.seconds(1.75));
        notificationBuilder.position(Pos.BOTTOM_RIGHT);
        notificationBuilder.owner(main.getPrimaryStage());
        notificationBuilder.show();
        updateHtml();
    }

    /**
     * Saves the current note to the server.
     */
    public void save() {
        if (server.isServerAvailable()) {
            textSelectSaver(lastClickedText);
            if (currentNote == null) return;

            currentNote.setNoteText(noteContent.getText());
            currentNote.setNoteTitle(title.getText());
            currentNote.setTags(tagUtils.findTags(noteContent.getText()));
            if (currentNote.getNoteTitle().isBlank()) {
                currentNote.setNoteTitle("Untitled");
                title.setText("Untitled"); //Make title appear as Untitled
            }

            currentNote = server.addNote(currentNote); //Now method targets currentNote
            updateHtml();
            loadNotes();
            searchSetup();
            textSelectSetter(lastClickedText);
            configUtils.writeConfig(config);
            textSelectSetter(lastClickedText);
        } else {
            showServerAlert();
        }
    }

    /**
     * Deletes currently selected note.
     */
    public void delete() {
        if (server.isServerAvailable()) {
            if (currentNote != null) {
                Optional<ButtonType> result = showDeleteNoteAlert();

                if (result.isPresent() && result.get() == ButtonType.OK) {
                    int index = notesList.getSelectionModel().getSelectedIndex();
                    server.deleteNoteByID(currentNote.getNoteId());
                    showNotifNoteDeleted();
                    currentNote = null;
                    currentFiles = null;
                    noteContent.setText("");
                    title.setText("");
                    save();
                    clearSearchBar();
                    loadNotes();
                    notesList.requestFocus();

                    if (index > 0) {
                        notesList.getSelectionModel().select(index - 1);
                    } else notesList.getSelectionModel().select(index);
                    if (currentNote != null) {
                        noteContent.setText(currentNote.getNoteText());
                        title.setText(currentNote.getNoteTitle());
                    }
                } else {
                    notesList.getSelectionModel().select(currentNote);
                }
            } else {
                Alert alert = new Alert(Alert.AlertType.WARNING, language.getBundle().getString("main.notif.selectToDelete"));
                alert.showAndWait().filter(response -> response == ButtonType.OK);
            }
        } else {
            showServerAlert();
        }
    }

    private Optional<ButtonType> showDeleteNoteAlert() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(language.getBundle().
                getString("conf.del.title"));
        alert.setHeaderText(language.getBundle().
                getString("conf.del.header") + " '" + currentNote.getNoteTitle() + "'");
        alert.setContentText(language.getBundle().
                getString("conf.del.text"));
        ((Button) alert.getDialogPane().lookupButton(ButtonType.OK))
                .setText(language.getBundle().getString("conf.ok"));
        ((Button) alert.getDialogPane().lookupButton(ButtonType.CANCEL))
                .setText(language.getBundle().getString("conf.cancel"));
        return alert.showAndWait();
    }

    private void showNotifNoteDeleted() {
        Notifications notificationBuilder = Notifications.create();
        notificationBuilder.title(currentNote.getNoteTitle()
                + " " + language.getBundle().getString("notif.del"));
        notificationBuilder.graphic(null);
        notificationBuilder.hideAfter(Duration.seconds(1.75));
        notificationBuilder.position(Pos.BOTTOM_RIGHT);
        notificationBuilder.owner(main.getPrimaryStage());
        notificationBuilder.show();
    }

    //endregion

    //region Alerts

    private void showServerAlert() {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(language.getBundle().getString("error.server.title"));
        alert.setHeaderText(language.getBundle().getString("error.server.header"));
        alert.setContentText(language.getBundle().getString("error.server.reload"));
        alert.showAndWait();
    }

    /**
     * Creates an error box informing user that title cannot be left empty
     */
    private void reportEmptyTitle() {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(language.getBundle().getString("error.title.title"));
        alert.setHeaderText(language.getBundle().getString("error.title.header"));
        alert.setContentText(language.getBundle().getString("error.title.text"));
        ((Button) alert.getDialogPane().lookupButton(ButtonType.OK)).setText(language.getBundle().getString("conf.ok"));
        alert.showAndWait();
    }

    //endregion

    //region Links
    /**
     * a function to call when you click a link to selcet it
     *
     * @param linkText name of the note to sellect
     */
    public void linkClick(String linkText) {
        clearSearchBar();
        boolean linkFound = false;
        int noteNumber = 0;

        for (int i = 0; i < notesList.getItems().size(); i++) {
            if (linkText.equals(notesList.getItems().get(i).getNoteTitle())) {
                linkFound = true;
                noteNumber = i;
                break;
            }
        }
        if (linkFound) {
            notesList.getSelectionModel().select(noteNumber);
            Platform.runLater(this::updateHtml);
        }
    }

    public void handleRedLink(String link) {
        addNote();
        title.setText(link);
        Platform.runLater(this::updateHtml);
        save();
    }


    //endregion

    //region Tags
    /**
     * a function to call when you click a tag to deselect/selcet it
     *
     * @param tagText name of the note to deselect/selcet
     */
    public void tagClick(String tagText) {
        for (int i = 0; i < tagsBox.getItems().size(); i++) {
            if (tagsBox.getItems().get(i).getText().equals(tagText)) {
                tagsBox.getItems().get(i).fire();
                return;
            }
        }
    }

    public void clearTags() {
        for (int i = 0; i < tagsBox.getItems().size(); i++) {
            tagsBox.getItems().get(i).setSelected(false);
        }
        searchSetup();
        updateTagList();
    }

    private ObservableList<Note> tagFilter(ObservableList<Note> items) {
        ArrayList<CheckBox> tags = new ArrayList<>(tagsBox.getItems());
        ArrayList<Note> arr = tagUtils.getFilteredNotes(items, tags);
        return FXCollections.observableList(arr);
    }

    private void updateTagList() {
        ArrayList<CheckBox> currentItems = new ArrayList<CheckBox>(tagsBox.getItems());
        List<String> tags = tagUtils.findTags(getNotesInCollection());
        boolean updateNeeded = currentItems.size() != tags.size();
        if (!updateNeeded) {
            for (int i = 0; i < currentItems.size(); i++) {
                if (!currentItems.get(i).getText().equals(tags.get(i))) {
                    updateNeeded = true;
                    if (currentItems.get(i).isSelected()) {
                        return;
                    }
                }
            }
        }
        if (updateNeeded) {
            ArrayList<String> activated = new ArrayList<>();
            for (int i = 0; i < tagsBox.getItems().size(); i++) {
                if (tagsBox.getItems().get(i).isSelected()) {
                    activated.add(tagsBox.getItems().get(i).getText());
                }
            }

            tagsBox.getItems().clear();
            for (String tag : tags) {
                CheckBox c = new CheckBox(tag);
                c.setOnAction(actionEvent -> {
                    searchSetup();
                    eliminateIrrelevantTags();
                });
                tagsBox.getItems().add(c);
            }

            for (String s : activated) {
                for (int j = 0; j < tagsBox.getItems().size(); j++) {
                    if (tagsBox.getItems().get(j).getText().equals(s)) {
                        tagsBox.getItems().get(j).setSelected(true);
                    }
                }
            }
        }
        eliminateIrrelevantTags();
    }

    private void eliminateIrrelevantTags() {
        List<String> relevantTags =
                tagUtils.findTags(new ArrayList<>(notesList.getItems()));
        for (int i = 0; i < tagsBox.getItems().size(); i++) {
            if (!tagsBox.getItems().get(i).isSelected() && !relevantTags
                    .contains(tagsBox.getItems().get(i).getText())) {
                tagsBox.getItems().remove(i);
                i--;
            }
        }
        List<String> currentTags = new ArrayList<>();
        for (int i = 0; i < tagsBox.getItems().size(); i++) {
            currentTags.add(tagsBox.getItems().get(i).getText());
        }
        for (String relevantTag : relevantTags) {
            if (!currentTags.contains(relevantTag)) {
                CheckBox c = new CheckBox(relevantTag);
                c.setOnAction(actionEvent -> {
                    searchSetup();
                    eliminateIrrelevantTags();
                });
                tagsBox.getItems().add(c);
            }
        }
    }


    //endregion

    //region Collections
    /**
     * Cycles to the next collection.
     */
    public void goToNextCollection() {
        int index = collectionsBox.getSelectionModel().getSelectedIndex();
        int lastIndex = collectionsBox.getItems().indexOf(collectionsBox.getItems().getLast()) - 1;
        if (index != lastIndex) {
            collectionsBox.getSelectionModel().selectNext();
        }
    }

    /**
     * Cycles to the previous collection.
     */
    public void goToPreviousCollection() {
        int index = collectionsBox.getSelectionModel().getSelectedIndex();
        if (index != 0) {
            collectionsBox.getSelectionModel().selectPrevious();
        }
    }

    /**
     * Sets up the selection box for currently available collections.
     */
    public void setupCollectionsSelect() {
        collectionsBox.getItems().clear();
        collectionsBox.getItems().add(language.getBundle().getString("main.collectConfig.all"));
        for (int i = 0; i < config.getCollections().size(); i++) {
            collectionsBox.getItems().add(config.getCollectionClientName(config.getCollections().get(i)));
        }
        collectionsBox.getItems().add(language.getBundle().getString("main.collectConfig.edit"));
        collectionsBox.setValue(language.getBundle().getString("main.collectConfig.all"));
    }

    /**
     * Listener for any new selections from the collections ComboBox.
     */
    private void collectionsSelectListener() {
        collectionsBox.valueProperty().addListener(((l, li, selectedCollection) -> {
            collectionSwapped = true;
        }));
    }

    /**
     * OnAction method for the collections ComboBox:
     * Refreshes client and shows notes from the selected collection,
     * or shows all notes if 'All' is selected,
     * or opens the Collections controller if 'Edit Collections...' is selected.
     */
    public void setCollection() {
        String selected = collectionsBox.getValue();

        try {
            if (selected.equals(language.getBundle().getString("main.collectConfig.edit"))) {
                configUtils.writeConfig(config);
                main.showCollections();
            }
            searchSetup();
            clearTags();
        } catch (NullPointerException e) {
            // Thrown when Overview window is reloaded after closing Collections window.
        }
    }

    /**
     * Creates the default collection and posts it to the server
     */
    private void createDefaultCollection() {
        Collection defaultCollection = new Collection("default");
        server.addCollection(config.findDefaultCollection());
    }

    public void saveCollection(String title, String clientName) {
        config = configUtils.readConfig();
        currentNote = server.getNoteByTitle(this.title.getText());

        if (config.hasCollection(new Collection(title))) {
            currentNote.setCollection(config.getCollectionByName(title));
            config.setCollectionClientName(config.getCollectionByName(title), clientName);
        } else {
            Collection c = new Collection(title);
            currentNote.setCollection(c);
            server.addCollection(c);
            config.addCollection(c, clientName);
        }
        currentNoteCollection.setText(config.getCollectionClientName(currentNote.getCollection()));
        save();
        setupCollectionsSelect();
    }

    public void deleteCollection() {
        if (currentNote != null) {
            currentNote.setCollection(config.findDefaultCollection());
            currentNoteCollection.setText("collection: " +
                    config.getCollectionClientName(currentNote.getCollection()));
            save();
            loadNotes();
        }
    }

    public void onCollectionEditClose() {
        config = configUtils.readConfig();
        setupCollectionsSelect();
    }

    private ArrayList<Note> getNotesInCollection() {
        collectionsBox.setCellFactory(listView -> new ListCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle(null);
                } else {
                    setText(item);
                    if (item.equals(config.getCollectionClientName
                            (config.findDefaultCollection()))) {
                        setStyle("-fx-font-weight: bold;");
                    } else {
                        setStyle("-fx-font-weight: normal;");
                    }
                }
            }
        });

        ArrayList<Note> notes = new ArrayList<>(server.getNotes());
        ArrayList<Note> result = new ArrayList<>();
        String selected = collectionsBox.getValue();
        if (selected == null) { selected = "1"; }
        for (Note note : notes) {
            if (selected.equals(config.getCollectionClientName(
                    note.getCollection())) ||
                    ((selected.equals(language.getBundle().getString("main.collectConfig.all"))
                            || selected.equals(language.getBundle().getString("main.collectConfig.edit"))
                            && config.hasCollectionByName(note.getCollection())))) {

                result.add(note);
            }
        }
        return result;
    }

    public void makeCollectionDefault(String title, String clientName) {
        currentNote = server.getNoteByTitle(this.title.getText());

        if (config.hasCollection(new Collection(title))) {
            config.setDefaultCollectionName(config.getCollectionByName(title));
        } else {
            config.setDefaultCollectionName(new Collection(title));
            server.addCollection(config.findDefaultCollection());
            config.addCollection(config.findDefaultCollection(), clientName);
        }
        currentNote.setCollection(config.findDefaultCollection());
        currentNoteCollection.setText(config.getCollectionClientName(currentNote.getCollection()));
        save();
        setupCollectionsSelect();
    }


    //endregion

    //region Search
    /**
     * Clears any text in searchBar upon call.
     */
    public void clearSearchBar() {
        for (int i = 0; i < tagsBox.getItems().size(); i++) {
            tagsBox.getItems().get(i).setSelected(false);
        }
        searchBar.clear();
        loadNotes();
        updateTagList();
    }
    /**
     * Sets up for possible input from user in searchBar.
     */
    public void searchSetup() {
        items = FXCollections.observableList
                (searchNotes(getNotesInCollection(), searchBar.getText(), searchConfigBox.getValue()));
        ObservableList<Note> filteredWithTags = tagFilter(items);
        notesList.setItems(filteredWithTags);
        setEditingArea();
    }

    /**
     * Perform filter based on any keyboard change on db listview.
     *
     * @param notes        the list of notes to be filtered.
     * @param text         the keyword in the search bar.
     * @param configString choiceBox input
     * @return filtered list of notes.
     */
    public List<Note> searchNotes(List<Note> notes, String text, String configString) {
        String allChoice = language.getBundle().getString("main.searchConfig.all");
        String titleChoice = language.getBundle().getString("main.searchConfig.title");
        String contentChoice = language.getBundle().getString("main.searchConfig.content");

        return notesUtils.searchNotes(notes, text, configString, allChoice, titleChoice, contentChoice);
    }

    /**
     * Listener for any input changes in text field of search bar.
     */
    public void searchBarListener() {
        searchBar.textProperty().addListener((observable, oldValue, newValue) -> {
            //System.out.println("searchBar changed from " + oldValue + " to " + newValue);
        });
    }

    /**
     * Sets input focus to the search bar.
     */
    public void focusOnSearch() {
        searchBar.requestFocus();
    }

    /**
     * Sets up the choiceBox for search to contain the required choices
     */
    private void setupSearchConfig() {
        String[] searchConfig = {language.getBundle().getString("main.searchConfig.all"),
                language.getBundle().getString("main.searchConfig.title"),
                language.getBundle().getString("main.searchConfig.content")};

        searchConfigBox.setValue(language.getBundle().getString("main.searchConfig.all"));
        searchConfigBox.getItems().addAll(searchConfig);
    }

    /**
     * Listener for any changes made to the selection of search Config.
     */
    private void searchConfigBoxListener() {
        searchConfigBox.valueProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                searchSetup();
                //System.out.println("Choice changed from '" + oldValue + "' to '" + newValue + "'");
            }
        });
    }


    //endregion

    //region Files
    public void addFile() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle(language.getBundle().getString("file.selectFile"));
        File file = fileChooser.showOpenDialog(null);
        if (file != null) {
            boolean duplicate = filePane.getChildren().stream().
                    anyMatch(fileLabel -> fileLabel instanceof Label
                            && ((Label) fileLabel).getText().equals(file.getName()));
            try {
                if (!duplicate) {
                    List<Long> metadata = notesUtils.getNoteFileMetadata(file);
                    byte[] data = notesUtils.getFileBytes(file);
                    EmbedFile embedFile = new EmbedFile(file.getName(), data, currentNote,
                            currentNote.getCollection(), metadata);

                    uploadFile(embedFile);
                    EmbedFile savedFile = server.getFile
                            (currentNote.getCollection().getName(), currentNote.getNoteTitle(),
                                    embedFile.getFileName());

                    Label fileLabel = new Label(savedFile.getFileName());
                    fileLabel.setStyle("-fx-padding: 3;" + "-fx-background-color: #FFFFFF;" +
                            "-fx-border-color: #000000;" + "-fx-text-fill: BLACK; -fx-border-radius: 5px;" +
                            "-fx-background-radius: 5px;" + "-fx-pref-height: 25px");
                    addFileMenu(savedFile, fileLabel);
                    filePane.getChildren().add(fileLabel);
                    fileAlter = true;
                    updateHtml();
                } else {
                    showFileFailAlert();
                }
            } catch (IOException e) {
                showFileFailAlert();
            }
        }
    }

    private void showFileFailAlert() {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText(language.getBundle().getString("file.uploadFail"));
        alert.showAndWait();
    }

    public void deleteFile(EmbedFile file) {
        fileAlter = true;
        Optional<Label> searchedLabel = filePane.getChildren()
                .stream().map(node -> (Label) node)
                .filter(label -> label.getText().equals(file.getFileName())).findFirst();

        if (searchedLabel.isPresent()) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle(language.getBundle().
                    getString("conf.delfile.title"));
            alert.setHeaderText(language.getBundle().
                    getString("conf.del.header") + " '" + file.getFileName() + "'");
            alert.setContentText(language.getBundle().
                    getString("conf.del.text"));
            ((Button) alert.getDialogPane().lookupButton(ButtonType.OK))
                    .setText(language.getBundle().getString("conf.ok"));
            ((Button) alert.getDialogPane().lookupButton(ButtonType.CANCEL))
                    .setText(language.getBundle().getString("conf.cancel"));
            Optional<ButtonType> result = alert.showAndWait();

            if (result.isPresent() && result.get() == ButtonType.OK) {
                Label label = searchedLabel.get();
                filePane.getChildren().remove(label);
                server.deleteEmbeddedFile(file.getFileId());
                updateHtml();
            }
        }
    }

    private void fetchFiles() {
        if (currentNote != null) {
            String noteName = currentNote.getNoteTitle();
            String collectName = currentNote.getCollection().getName();
            currentFiles = new ArrayList<>(server.getNoteFiles(collectName, noteName));

            reformatFilePane(currentFiles);
        }
    }

    private void reformatFilePane(ArrayList<EmbedFile> files) {
        filePane.getChildren().clear();
        files.forEach(file -> {
            Label fileLabel = new Label(file.getFileName());
            fileLabel.setStyle("-fx-padding: 3;" + "-fx-background-color: #FFFFFF;" +
                    "-fx-border-color: #000000;" + "-fx-text-fill: BLACK; -fx-border-radius: 5px;" +
                    "-fx-background-radius: 5px;" + "-fx-pref-height: 25px");
            addFileMenu(file, fileLabel);
            filePane.getChildren().add(fileLabel);
        });
    }

    private void addFileMenu(EmbedFile embedFile, Label fileLabel) {
        ContextMenu contextMenu = new ContextMenu();
        MenuItem downloadItem = new MenuItem(language.getBundle().getString("menufile.download"));
        MenuItem renameItem = new MenuItem(language.getBundle().getString("menufile.rename"));
        MenuItem deleteItem = new MenuItem(language.getBundle().getString("menufile.delete"));
        MenuItem infoItem = new MenuItem((language.getBundle().getString("menufile.viewinfo")));

        downloadItem.setOnAction(e -> downloadFile(embedFile));
        renameItem.setOnAction(e -> renameFile(embedFile, fileLabel));
        deleteItem.setOnAction(e -> deleteFile(embedFile));
        infoItem.setOnAction(e -> showFileInfo(embedFile));

        contextMenu.getItems().add(downloadItem);
        contextMenu.getItems().add(renameItem);
        contextMenu.getItems().add(deleteItem);
        contextMenu.getItems().add(infoItem);

        fileLabel.setOnContextMenuRequested(e -> contextMenu.show(fileLabel, e.getScreenX(), e.getScreenY()));
    }

    private void showFileInfo(EmbedFile embedFile) {
        Dialog<String> infoDialog = new Dialog<>();
        infoDialog.setTitle(embedFile.getFileName() + " " + language.getBundle().getString("file.properties"));
        ButtonType button = new ButtonType("Ok", ButtonBar.ButtonData.OK_DONE);
        infoDialog.setContentText(embedFile.info());
        infoDialog.getDialogPane().getButtonTypes().add(button);
        infoDialog.showAndWait();
    }

    private void downloadFile(EmbedFile embedFile) {
        File file = null;
        file = convertToFile(embedFile);
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle(language.getBundle().getString("file.download"));
        String fileName = file.getName();
        String fileType = "";
        int fileTypeDot = fileName.lastIndexOf(".");
        if (fileTypeDot > 0 && fileTypeDot < fileName.length() - 1) {
            fileType = fileName.substring(fileTypeDot);
        }
        fileChooser.setInitialFileName(fileName);
        File downloadFile = fileChooser.showSaveDialog(null);
        if (downloadFile != null) {
            if (!downloadFile.getName().endsWith(fileType)) {
                downloadFile = new File(downloadFile.getAbsolutePath() + fileType);
            }

            try {
                Files.copy(file.toPath(), downloadFile.toPath());
                List<Long> metadata = embedFile.getMetadata();
                Files.setAttribute(downloadFile.toPath(), "basic:creationTime", FileTime.fromMillis(metadata.get(0)));
                Files.setAttribute(downloadFile.toPath(), "basic:lastModifiedTime", FileTime.fromMillis(metadata.get(0)));
                Files.setAttribute(downloadFile.toPath(), "basic:lastAccessTime", FileTime.fromMillis(metadata.get(0)));
            } catch (IOException e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.initModality(Modality.APPLICATION_MODAL);
                alert.setContentText(language.getBundle().getString("file.downloadFail"));
                alert.showAndWait();
            }
        }
    }

    private void renameFile(EmbedFile file, Label fileLabel) {
        fileAlter = true;
        TextInputDialog dialog = new TextInputDialog("");
        dialog.setTitle(language.getBundle().getString("file.renameFile"));
        dialog.setHeaderText(language.getBundle().getString("file.renameFile"));
        dialog.setContentText(language.getBundle().getString("file.renamePrompt"));
        ((Button) dialog.getDialogPane().lookupButton(ButtonType.OK))
                .setText(language.getBundle().getString("conf.ok"));
        ((Button) dialog.getDialogPane().lookupButton(ButtonType.CANCEL))
                .setText(language.getBundle().getString("conf.cancel"));
        Optional<String> result = dialog.showAndWait();
        result.ifPresent(newName -> {
            if (newName.isEmpty()) {
                return;
            }
            server.renameFile(file.getFileId(), newName);
            String newFileName = server.getFileByID(file.getFileId()).getFileName();
            fileLabel.setText(newFileName);
            fetchFiles();
            updateHtml();
        });
    }

    private File convertToFile(EmbedFile embedFile) {
        File tempDir = new File(System.getProperty("java.io.tmpdir"));
        File file = new File(tempDir, embedFile.getFileName());
        try (FileOutputStream fileOutputStream = new FileOutputStream(file)) {
            fileOutputStream.write(embedFile.getFile());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return file;
    }

    /**
     * Uploads the selected file to DB.
     *
     * @param selectedFile the selected file
     */
    private void uploadFile(EmbedFile selectedFile) {
        server.addEmbeddedFile(selectedFile);
    }


    //endregion

    //region Language
    public ImageView generateImage(String url, int width, int height) {
        ImageView imageView = new ImageView(url);
        imageView.setFitWidth(width);
        imageView.setFitHeight(width);

        return imageView;
    }

    public HBox generateHBox(String languageCode) {
        Label label = new Label(getLanguageLabel(languageCode));
        label.setTextFill(Color.BLACK);
        label.setFont(new Font(12));
        String fileName = getLanguageIcon(languageCode);
        HBox hbox = new HBox(generateImage(fileName, 21, 8), label);
        hbox.setAlignment(Pos.CENTER_LEFT);
        hbox.setSpacing(5);

        return hbox;
    }
    public String getLanguageLabel(String languageCode) {
        return switch (languageCode) {
            case "nl" -> language.getBundle().getString("main.lang.dutch");
            case "ru" -> language.getBundle().getString("main.lang.russian");
            case "de" -> language.getBundle().getString("main.lang.german");
            case "fr" -> language.getBundle().getString("main.lang.french");
            default -> language.getBundle().getString("main.lang.english");
        };
    }

    public String getLanguageIcon(String languageCode) {
        return switch (languageCode) {
            case "nl" -> "client/scenes/icons/netherlands.png";
            case "ru" -> "client/scenes/icons/russia.png";
            case "de" -> "client/scenes/icons/germany.png";
            case "fr" -> "client/scenes/icons/france.png";
            default -> "client/scenes/icons/united-states.png";
        };
    }

    private void setupLanguageSelect() {
        ObservableList<LanguageItem> languageItems =
                FXCollections.observableArrayList(
                        new LanguageItem("en",
                                language.getBundle().getString("main.lang.english"),
                                "client/scenes/icons/united-states.png"),
                        new LanguageItem("nl",
                                language.getBundle().getString("main.lang.dutch"),
                                "client/scenes/icons/netherlands.png"),
                        new LanguageItem("ru",
                                language.getBundle().getString("main.lang.russian"),
                                "client/scenes/icons/russia.png"),
                        new LanguageItem("de",
                                language.getBundle().getString("main.lang.german"),
                                "client/scenes/icons/germany.png"),
                        new LanguageItem("fr",
                                language.getBundle().getString("main.lang.french"),
                                "client/scenes/icons/france.png"));
        languageSelect.setItems(languageItems);

        languageSelect.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(LanguageItem item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setGraphic(null);
                } else {
                    setGraphic(createLanguageHBox(item));
                }
            }
        });

        languageSelect.setButtonCell(new ListCell<LanguageItem>() {
            @Override
            protected void updateItem(LanguageItem item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setGraphic(null);
                } else {
                    setGraphic(createLanguageHBox(item));
                }
            }
        });

        Locale locale = language.getLocale();
        for (LanguageItem item : languageItems) {
            if (locale.getLanguage().equals(item.getLanguageCode())) {
                languageSelect.setValue(item);
                break;
            }
        }
    }

    private HBox createLanguageHBox(LanguageItem item) {
        Label label = new Label(item.getLabel());
        label.setTextFill(Color.BLACK);
        label.setFont(new Font(12));

        ImageView imageView = generateImage(item.getIconPath(), 21, 8);
        HBox hBox = new HBox(imageView, label);
        hBox.setAlignment(Pos.CENTER_LEFT);
        hBox.setSpacing(5);

        return hBox;
    }

    public void swapLanguageListener() {
        languageSelect.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> {
                String selectedLang = newValue.getLanguageCode();

                switch (selectedLang) {
                    case "en" -> {
                        if (!language.getLocale().equals(new Locale("en", "US"))) {
                            language.swapLanguage(new Locale("en", "US"));
                            config.setLanguage(language.getBundle().getLocale());
                            configUtils.writeConfig(config);
                            Main.reload(language.getLocale());
                        }
                    }
                    case "nl" -> {

                        if (!language.getLocale().equals(new Locale("nl", "NL"))) {
                            language.swapLanguage(new Locale("nl", "NL"));
                            config.setLanguage(language.getBundle().getLocale());
                            configUtils.writeConfig(config);
                            Main.reload(language.getLocale());
                        }
                    }
                    case "ru" -> {
                        if (!language.getLocale().equals(new Locale("ru", "RU"))) {
                            language.swapLanguage(new Locale("ru", "RU"));
                            config.setLanguage(language.getBundle().getLocale());
                            configUtils.writeConfig(config);
                            Main.reload(language.getLocale());
                        }
                    }
                    case "fr" -> {
                        if (!language.getLocale().equals(new Locale("fr", "FR"))) {
                            language.swapLanguage(new Locale("fr", "FR"));
                            config.setLanguage(language.getBundle().getLocale());
                            configUtils.writeConfig(config);
                            Main.reload(language.getLocale());
                        }
                    }
                    case "de" -> {
                        if (!language.getLocale().equals(new Locale("de", "DE"))) {
                            language.swapLanguage(new Locale("de", "DE"));
                            config.setLanguage(language.getBundle().getLocale());
                            configUtils.writeConfig(config);
                            Main.reload(language.getLocale());
                        }
                    }
                }
            });
    }


    //endregion

    //region Getters/Setters
    /**
     * Sets the last clicked input to noteContent
     */
    public void contentClickListener() {
        setLastClickedInput(noteContent);
    }
    /**
     * Sets the last clicked input to title
     */
    public void titleClickListener() {
        setLastClickedInput(title);
    }

    /**
     * Setter for the most recently set textfield/area
     *
     * @param inputControl the textfield that was accessed.
     */
    private void setLastClickedInput(TextInputControl inputControl) {
        lastClickedText = inputControl;
    }

    /**
     * Upon launch,
     * first note in listView is selected in order to prevent empty saves to no selected note.
     */
    private void setDefaultSelect() {
        notesList.getSelectionModel().select(0);
    }

    /**
     * If a typing in the title field is detected,
     * attribute is set to true. Cant figure out how to link
     * parameter methods to elements so this is temporary will fix later.
     */
    public void titleTypeDetect() {
        setTitleTyped(true);
    }

    /**
     * If a typing in the content field is detected, attribute is set to true.
     */
    public void contentTypeDetect() {
        setContentTyped(true);
    }

    /**
     * If a typing in the tag field is detected, attribute is set to true.
     */
    public void tagTypeDetect() {
        setTagTyped(true);
    }

    /**
     * Getter for title typed.
     *
     * @return titleTyped.
     */
    public boolean isTitleTyped() {
        return titleTyped;
    }

    /**
     * Setter for titleTyped
     *
     * @param titleTyped titleTyped
     */
    public void setTitleTyped(boolean titleTyped) {
        this.titleTyped = titleTyped;
    }

    /**
     * Getter for contentTyped
     *
     * @return returns contentTyped
     */
    public boolean isContentTyped() {
        return contentTyped;
    }

    /**
     * Setter for content typed
     *
     * @param contentTyped return contentTyped.
     */
    public void setContentTyped(boolean contentTyped) {
        this.contentTyped = contentTyped;
    }

    /**
     * Getter for tagTyped
     *
     * @return tagTyped
     */
    public boolean isTagTyped() {
        return tagTyped;
    }

    /**
     * Setter for tagTyped.
     *
     * @param tagTyped setter
     */
    public void setTagTyped(boolean tagTyped) {
        this.tagTyped = tagTyped;
    }

    /**
     * This is used exclusively for periodic saves, trying to fix empty title with this.
     *
     * @return whether both note content and title have something in them.
     */
    public boolean verifyContentTitleSave() {
        return (!noteContent.getText().isBlank() && !title.getText().isBlank());
    }

    /**
     * And this is for debounce, just checks the title field.
     *
     * @return whether title is empty.
     */
    public boolean verifyTitleSave() {
        return (!title.getText().isBlank());
    }

    public boolean getTitleEditing() {
        return this.titleEditing;
    }


    //endregion

    /**
     * Updates the HTML displayed in the WebView control.
     */
    public void updateHtml() {
        if (!previousText.equals(noteContent.getText()) || fileAlter) {
            int scrollValueV = getVScrollValue(webView);
            int scrollValueH = getHScrollValue(webView);
            fileAlter = false;
            previousText = noteContent.getText();

            WebEngine e = webView.getEngine();
            e.setUserStyleSheetLocation(Objects.requireNonNull(getClass()
                    .getResource("webview.css")).toString());

            Collection collection = null;
            if (currentNote != null) {
                collection = currentNote.getCollection();
            }
            String resultingHtml = markdownUtils.renderHtml(noteContent.getText(), server, currentNote, collection);
            e.loadContent(resultingHtml);

            // wait for the page loading to complete
            e.getLoadWorker().stateProperty().addListener((obs, oldState, newState) -> {

                if (newState == Worker.State.SUCCEEDED) {
                    Platform.runLater(() -> {
                        JSObject window = (JSObject) e.executeScript("window");
                        window.setMember("crtl", this);
                        scrollTo(webView, scrollValueH, scrollValueV);
                    });
                }
            });
            e.setJavaScriptEnabled(true);
            e.setOnAlert(event -> {
                System.out.println("JavaScript Alert: " + event.getData());
            });
        }
    }

    /**
     * Saves any highlights made by the user in the most recent textfield.
     *
     * @param selectedText the most recently selected text field.
     */
    private void textSelectSaver(TextInputControl selectedText) {
        try {
            highlightStart = selectedText.getSelection().getStart();
            highlightEnd = selectedText.getSelection().getEnd();
        } catch (NullPointerException e) {}
    }

    /**
     * Sets the selected text of most recent textfield
     *
     * @param selectedText the saved selected highlight of the user.
     */
    private void textSelectSetter(TextInputControl selectedText) {
        try {
            selectedText.selectRange(highlightStart, highlightEnd);
        } catch (NullPointerException e) {
        }
    }

    /**
     * Is accessed by manual save button.
     */
    public void saveButtonAction() {
        if (server.isServerAvailable()) {
            save();
            Notifications notificationBuilder = Notifications.create();
            notificationBuilder.title(language.getBundle().getString("notif.saved"));
            notificationBuilder.graphic(null);
            notificationBuilder.hideAfter(Duration.seconds(1.75));
            notificationBuilder.position(Pos.BOTTOM_RIGHT);
            notificationBuilder.owner(main.getPrimaryStage());
            notificationBuilder.show();
        } else {
            showServerAlert();
        }
    }

    /**
     * Sets text field content to what is selected in listview
     *
     * @param note note
     */
    private void setTextFields(Note note) {
        title.setText(note.getNoteTitle());
        noteContent.setText(note.getNoteText());
    }

    /**
     * Listener for title text field.
     */
    private void titleListener() {
        title.focusedProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue) {
                if (title.getText().isEmpty()) {
                    reportEmptyTitle();
                    title.requestFocus();
                }
                if (notesList.getItems().stream().anyMatch(note -> note.getNoteTitle().equals(title.getText()))) {
                    titleEditing = newValue;
                    save();

                    boolean enableDuplicate = notesList.getItems().
                            get(previousIndex).getNoteTitle().equals(title.getText());

                    if (!enableDuplicate) {
                        title.setText(notesList.getItems().get(previousIndex).getNoteTitle());
                        notesList.getSelectionModel().select(previousIndex);

                        Notifications notificationBuilder = Notifications.create();
                        notificationBuilder.title(language.getBundle().getString("notif.renamed"));
                        notificationBuilder.graphic(null);
                        notificationBuilder.hideAfter(Duration.seconds(1.75));
                        notificationBuilder.position(Pos.BOTTOM_RIGHT);
                        notificationBuilder.owner(main.getPrimaryStage());
                        notificationBuilder.show();
                    }
                } else {
                    titleEditing = newValue;
                    save();
                }
            } else {
                titleEditing = newValue;
            }
        });
    }

    /**
     * Scrolls to the specified position.
     *
     * @param view web view that shall be scrolled
     * @param x    horizontal scroll value
     * @param y    vertical scroll value
     *             credit to miho on SO
     */
    private void scrollTo(WebView view, int x, int y) {
        view.getEngine().executeScript("window.scrollTo(" + x + ", " + y + ")");
    }

    /**
     * Returns the vertical scroll value, i.e. thumb position.
     * This is equivalent to {@link javafx.scene.control.ScrollBar#getValue().
     *
     * @param view
     * @return vertical scroll value
     * credit to miho on SO
     */
    private int getVScrollValue(WebView view) {
        return (Integer) view.getEngine().executeScript("document.body.scrollTop");
    }

    /**
     * Returns the horizontal scroll value, i.e. thumb position.
     * This is equivalent to {@link javafx.scene.control.ScrollBar#getValue()}.
     *
     * @param view
     * @return horizontal scroll value
     * credit to miho on SO
     */
    private int getHScrollValue(WebView view) {
        return (Integer) view.getEngine().executeScript("document.body.scrollLeft");
    }
}