package client.scenes;

import client.MyFXML;
import client.MyModule;
import client.utils.ServerUtils;
import com.google.inject.Injector;
import commons.Collection;
import jakarta.inject.Inject;
import javafx.fxml.FXML;

import javafx.scene.control.*;

import static com.google.inject.Guice.createInjector;

public class CollectionsCtrl {

    @FXML
    private Button addButton;
    @FXML
    private Button removeButton;
    @FXML
    private Button refreshButton;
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
    private CheckBox isNewCollection;
    @FXML
    private ListView<Collection> collectionsList;

    private ServerUtils server;
    private MainCtrl main;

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
    }

    private void setInitialValues() {
        titleText.setText("");
        serverText.setText("");
        serverNameText.setText("");
        isNewCollection.setSelected(false);
    }


    public void add() {}

    public void save(){
        main.saveCollection(titleText.getText());
    }

    public void makeDefault() {
        main.makeCollectionDefault(titleText.getText());
    }

    public void remove() {

    }

    public void onTitleType(){

    }

    public void onServerType(){

    }

    public void onServerNameType(){

    }


}
