package client.scenes;

import client.objects.Config;
import client.utils.CollectionsUtils;
import client.utils.ConfigUtils;
import client.utils.LanguageUtils;
import client.utils.ServerUtils;
import commons.Collection;
import commons.Status;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.UriBuilderException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;

import javafx.scene.control.*;
import org.apache.commons.validator.routines.UrlValidator;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class CollectionsCtrl {

    @FXML
    private Button addButton;
    @FXML
    private Button removeButton;
    @FXML
    private Button defaultButton;
    @FXML
    private Button saveButton;
    @FXML
    private Button backButton;
    @FXML
    private TextField titleText;
    @FXML
    private TextField serverText;
    @FXML
    private TextField serverNameText;
    @FXML
    private Label statusLabel;
    @FXML
    private ListView<Collection> collectionsList;

    private final ServerUtils server;
    private final LanguageUtils language;
    private final ConfigUtils configUtils;
    private final CollectionsUtils collectionsUtils;
    private final MainCtrl main;
    private Config config;

    private int previousIndex;
    private int untitledNumber;
    private Collection currentCollection;
    private final Set<Collection> newlyAdded;

    /**
     * Constructor for CollectionsCtrl:
     * Injects dependency w/ Primary stage
     * @param server ServerUtils
     * @param main primary stage
     * @param language The language switching utility
     * @param configUtils ConfigUtils
     */
    @Inject
    public CollectionsCtrl(ServerUtils server, MainCtrl main, LanguageUtils language,
                           ConfigUtils configUtils, CollectionsUtils collectionsUtils) {
        this.server = server;
        this.main = main;
        this.language = language;
        this.configUtils = configUtils;
        this.collectionsUtils = collectionsUtils;
        this.previousIndex = -1;
        currentCollection = null;
        untitledNumber = 1;
        newlyAdded = new HashSet<Collection>();
    }

    public void setup() {
        config = configUtils.readConfig();
        newlyAdded.clear();
        showCollectionListener();
        loadCollections();
        if (currentCollection == null) {
            setInitialValues();
        }
        else {
            setTextFields(currentCollection);
        }
    }

    /**
     * Loads collections into the left menu
     */
    public void loadCollections() {
        List<Collection> collections = server.getCollections();
        collectionsList.setItems(FXCollections.observableList(collections));
    }

    private void setInitialValues() {
        titleText.setText("");
        serverText.setText("");
        serverNameText.setText("");
        statusLabel.setText(language.getBundle().getString("collect.status.notreach"));
    }

    public void showCollectionListener() {
        collectionsList.getSelectionModel().selectedItemProperty().addListener(
                (li, l, collection) -> {
                    try {
                        int newIndex = collectionsList.getSelectionModel().getSelectedIndex();
                        currentCollection = collection;

                        if(newIndex != -1  && newIndex != previousIndex){
                            previousIndex = newIndex;
                            setTextFields(collection);
                        }
                    }
                    catch (NullPointerException e) {}
                }
        );
    }

    public void setTextFields(Collection collection) {
        if(collectionsUtils.nameIsUntitled(collection)) { // check if a string is of form `untitled-<positive non-zero integer>`
            int number = collectionsUtils.getUntitledNum(collection);
            titleText.setText("Untitled " + number);
        }
        else {
            titleText.setText(config.getCollectionClientName(collection));
        }
        serverText.setText("http://localhost:8080/");
        serverNameText.setText(collection.getName());
        updateStatusLabel();
    }

    public void add() {
        currentCollection = new Collection("untitled-" + untitledNumber);
        newlyAdded.add(currentCollection);
        ObservableList<Collection> collections = collectionsList.getItems();
        collections.add(currentCollection);
        updateUntitledNumber(collections);
        collectionsList.setItems(collections);
        setTextFields(currentCollection);
    }

    private void updateUntitledNumber(ObservableList<Collection> collections) {
        for(Collection collection: collections) {
            if(collection.getName().matches(
                    "untitled-[1-9]+[0-9]*")) { // check if a string is of form `untitled-<positive non-zero integer>`
                int number = collectionsUtils.getUntitledNum(collection);
                untitledNumber = Math.max(untitledNumber, number + 1);
            }
        }
    }

    public void save() {
        if(!serverNameText.getText().equals(currentCollection.getName()) && !newlyAdded.contains(currentCollection)){
            if(currentCollection.getName().equals(config.getDefaultCollectionName())){
                config.setDefaultCollectionName(new Collection(serverNameText.getText()));
            }
            config.deleteCollectionByName(currentCollection.getName());
            currentCollection = server.updateCollection(currentCollection, serverNameText.getText());
            config.addCollection(currentCollection, titleText.getText());
        }
        configUtils.writeConfig(config);
        main.saveCollection(serverNameText.getText(), titleText.getText());
    }

    public void makeDefault() {
        save();
        main.makeCollectionDefault(serverNameText.getText(), titleText.getText());
    }

    public void remove() {
        if (currentCollection == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING,
                    language.getBundle().getString("collect.alert.noSelect"));
            alert.showAndWait()
                    .filter(response -> response == ButtonType.OK);
            return;
        }

        if(currentCollection.equals(config.findDefaultCollection())){
            Alert defaultDeletionAlert = new Alert(Alert.AlertType.WARNING,
                    language.getBundle().getString("collect.alert.noDefault"));
            defaultDeletionAlert.showAndWait()
                    .filter(response -> response == ButtonType.OK);
            return;
        }

        if(newlyAdded.contains(currentCollection)){
            Alert unsavedDeletionAlert = new Alert(Alert.AlertType.WARNING,
                    language.getBundle().getString("collect.alert.noRemove"));
            unsavedDeletionAlert.showAndWait()
                    .filter(response -> response == ButtonType.OK);
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(language.getBundle().getString("conf.del.title"));
        alert.setHeaderText(language.getBundle()
                .getString("conf.del.header") + " '" + config.getCollectionClientName(currentCollection) + "'");
        alert.setContentText(language.getBundle()
                .getString("conf.del.text"));
        ((Button) alert.getDialogPane().lookupButton(ButtonType.OK))
                .setText(language.getBundle().getString("conf.ok"));
        ((Button) alert.getDialogPane().lookupButton(ButtonType.CANCEL))
                .setText(language.getBundle().getString("conf.cancel"));
        Optional<ButtonType> result = alert.showAndWait();

        if(result.isPresent() && result.get() == ButtonType.OK){
            server.deleteCollection(currentCollection, config.findDefaultCollection());
            config.deleteCollection(currentCollection);
            main.deleteCollection(); // Remove all notes from collection on frontend
            currentCollection = config.findDefaultCollection(); // Select default collection because why not
            loadCollections();

            collectionsList.requestFocus();
            collectionsList.getSelectionModel().select(getDefaultIndex());
            setTextFields(currentCollection);
        }
    }

    public void close(){
        configUtils.writeConfig(config);
        main.closeCollectionCtrl();
    }

    public int getDefaultIndex() {
        int idx = -1;
        List<Collection> items = collectionsList.getItems();
        for(int i = 0; i < items.size(); i++){
            if(items.get(i).equals(config.findDefaultCollection())){
                idx = i;
                break;
            }
        }
        return idx;
    }

    public void onTitleType(){
        updateStatusLabel();
    }

    public void onServerType(){
        if(validateURL()) {
            updateStatusLabel();
        }
        else{
            statusLabel.setText(language.getBundle().getString("collect.status.notvalid"));
        }
    }

    public void onServerNameType(){
        updateStatusLabel();
    }

    public boolean validateURL() {
        UrlValidator urlValidator = new UrlValidator(UrlValidator.ALLOW_LOCAL_URLS);
        return urlValidator.isValid(serverText.getText());
    }

    public void updateStatusLabel() {
        try {
            if (!server.isServerAvailable(serverText.getText())) {
                statusLabel.setText(language.getBundle().getString("collect.status.notreach"));
                return;
            }
        }
        catch(UriBuilderException _){
            statusLabel.setText(language.getBundle().getString("collect.status.notvalid"));
            return;
        }
        if(!serverNameText.getText().isEmpty()) {
            Status collectionStatus = server.checkCollectionStatus(serverNameText.getText(), newlyAdded.contains(currentCollection));

            switch(collectionStatus.getExplanation()){
                case "Collection already exists":
                    statusLabel.setText(language.getBundle().getString("status.alreadyexists"));
                    break;
                case "Collection will be updated":
                    statusLabel.setText(language.getBundle().getString("status.notfound"));
                    break;
                case "Duplicate exists":
                    statusLabel.setText(language.getBundle().getString("status.duplicate"));
                    break;
                case "The collection will be created":
                    statusLabel.setText(language.getBundle().getString("status.created"));
                    break;
                case "An internal error has occurred":
                    statusLabel.setText(language.getBundle().getString("status.error"));
                    break;
                default:
                    statusLabel.setText(language.getBundle().getString("status.error"));
            }
        }
        else{
            statusLabel.setText(language.getBundle().getString("collect.status.empty"));
        }

    }


}
