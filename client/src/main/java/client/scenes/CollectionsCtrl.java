package client.scenes;

import client.ClientCollection;
import client.Config;
import client.MyFXML;
import client.MyModule;
import client.utils.ConfigUtils;
import client.utils.ServerUtils;
import com.google.inject.Injector;
import commons.Collection;
import jakarta.inject.Inject;
import javafx.fxml.FXML;

import javafx.scene.control.*;

import static com.google.inject.Guice.createInjector;

public class CollectionsCtrl {

    @FXML
    private Button addBtn;
    @FXML
    private Button removeBtn;
    @FXML
    private Button refreshBtn;
    @FXML
    private Button defaultBtn;
    @FXML
    private Button saveBtn;
    @FXML
    private TextField titleTxt;
    @FXML
    private TextField serverTxt;
    @FXML
    private TextField collectionTxt;
    @FXML
    private Label statusLbl;
    @FXML
    private CheckBox isNewCollection;
    @FXML
    private ListView<Collection> collectionsList;

    private ServerUtils server;
    private MainCtrl main;
    private OverviewCtrl overviewCtrl;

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
        titleTxt.setText("");
        serverTxt.setText("");
        collectionTxt.setText("");
        isNewCollection.setSelected(false);
    }


    public void saveCollection() {
        Config config = ConfigUtils.readConfig();
        config.addCollection(new ClientCollection(
                titleTxt.getText(),
                serverTxt.getText(),
                collectionTxt.getText(),
                false   // the collection just added will be not default
        ));
        ConfigUtils.writeConfig(config);
        this.setInitialValues();
    }

}
