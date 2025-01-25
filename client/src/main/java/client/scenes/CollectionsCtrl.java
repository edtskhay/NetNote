package client.scenes;

import client.Config;
import client.MyFXML;
import client.MyModule;
import client.utils.ConfigUtils;
import client.utils.ServerUtils;
import com.google.inject.Injector;
import commons.Collection;
import commons.Status;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.UriBuilderException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;

import javafx.scene.control.*;
import org.apache.commons.validator.routines.UrlValidator;

import java.net.URISyntaxException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static com.google.inject.Guice.createInjector;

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
    private final MainCtrl main;
    private Config config;

    private int previousIndex;
    private int untitledNumber;
    private Collection currentCollection;
    private final Set<Collection> newlyAdded;

    private static final Injector INJECTOR = createInjector(new MyModule());
    private static final MyFXML FXML = new MyFXML(INJECTOR);

    /**
     * Constructor for CollectionsCtrl:
     * Injects dependency w/ Primary stage
     * @param server ServerUtils
     * @param main primary stage
     */
    @Inject
    public CollectionsCtrl(ServerUtils server, MainCtrl main) {
        this.server = server;
        this.main = main;
        this.previousIndex = -1;
        currentCollection = null;
        untitledNumber = 1;
        newlyAdded = new HashSet<Collection>();
    }

    public void setup() {
        config = ConfigUtils.readConfig();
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
        statusLabel.setText("Server not reachable");
    }

    public void showCollectionListener() {
        collectionsList.getSelectionModel().selectedItemProperty().addListener(
                (_, _, collection) -> {
                    try {
                        int newIndex = collectionsList.getSelectionModel().getSelectedIndex();
                        currentCollection = collection;

                        if(newIndex != -1  && newIndex != previousIndex){
                            previousIndex = newIndex;
                            setTextFields(collection);
                        }
                    }
                    catch (NullPointerException _) {}
                }
        );
    }

    public void setTextFields(Collection collection) {
        if(collection.getName().matches("untitled-[1-9]+[0-9]*")) { // check if a string is of form `untitled-<positive non-zero integer>`
            int number = Integer.parseInt(collection.getName().split("-")[1]);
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
            if(collection.getName().matches("untitled-[1-9]+[0-9]*")) { // check if a string is of form `untitled-<positive non-zero integer>`
                int number = Integer.parseInt(collection.getName().split("-")[1]);
                untitledNumber = Math.max(untitledNumber, number + 1);
            }
        }
    }

    public void save(){
        if(!serverNameText.getText().equals(currentCollection.getName()) && !newlyAdded.contains(currentCollection)){
            if(currentCollection.getName().equals(config.getDefaultCollectionName())){
                config.setDefaultCollectionName(new Collection(serverNameText.getText()));
            }
            config.deleteCollectionByName(currentCollection.getName());
            currentCollection = server.updateCollection(currentCollection, serverNameText.getText());
            config.addCollection(currentCollection, titleText.getText());
            ConfigUtils.writeConfig(config);
        }
        main.saveCollection(serverNameText.getText(), titleText.getText());
    }

    public void makeDefault() {
        save();
        main.makeCollectionDefault(serverNameText.getText(), titleText.getText());
    }

    public void remove() {

    }

    public void onTitleType(){
        updateStatusLabel();
    }

    public void onServerType(){
        if(validateURL()) {
            updateStatusLabel();
        }
        else{
            statusLabel.setText("Not a valid server URL");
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
                statusLabel.setText("Server not reachable");
                return;
            }
        }
        catch(UriBuilderException _){
            statusLabel.setText("Not a valid server URL");
            return;
        }
        if(!serverNameText.getText().isEmpty()) {
            Status collectionStatus = server.checkCollectionStatus(serverNameText.getText(), newlyAdded.contains(currentCollection));
            statusLabel.setText(collectionStatus.getExplanation());
        }
        else{
            statusLabel.setText("Empty collection name");
        }

    }


}
