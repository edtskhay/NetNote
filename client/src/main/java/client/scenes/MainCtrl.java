package client.scenes;

import client.utils.LanguageUtils;
import client.utils.ServerUtils;
import commons.Config;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Pair;

public class MainCtrl {

    private Stage primaryStage;
    private Stage collectionStage;

    private Scene overviewScene;
    private OverviewCtrl overviewCtrl;

    private Scene collectionsScene;
    private CollectionsCtrl collectionsCtrl;

    /**
     * Initializes the Primary stage.
     * @param languageutils dependency injection for languageUtils
     * @param serverUtils  dependency injection of serverUtils
     * @param primaryStage Primary stage
     * @param overview     Overview scene
     * @param collections  Collections scene
     */
    public void initialize(LanguageUtils languageutils, ServerUtils serverUtils, Stage primaryStage,
                           Pair<OverviewCtrl, Parent> overview,
                           Pair<CollectionsCtrl, Parent> collections) {
        this.primaryStage = primaryStage;
        this.overviewCtrl = overview.getKey();
        this.overviewScene = new Scene(overview.getValue());
        this.collectionsCtrl = collections.getKey();
        this.collectionsScene = new Scene(collections.getValue());

        showOverview();
        overviewCtrl.setup();
        primaryStage.show();

        collectionStage = new Stage();
        collectionStage.initModality(Modality.APPLICATION_MODAL);
        collectionStage.setOnCloseRequest(_ -> {
            overviewCtrl.setupCollectionsSelect();
        });

        primaryStage.setOnCloseRequest(_ -> {
            overviewCtrl.writeConfig();
        });

        new Thread(new DebounceAutosave(overviewCtrl)).start();
        new Thread(new PeriodicAutosave(overviewCtrl)).start();
    }

    /**
     * Sets the scene of the primary stage to the Overview scene.
     */
    public void showOverview() {
        primaryStage.setScene(overviewScene);
    }

    /**
     * Sets the scene of the primary stage to the Collections scene.
     */
    public void showCollections() {
        collectionStage.setScene(collectionsScene);
        collectionStage.show();
    }
}
