package client.scenes;

import client.utils.ServerUtils;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.util.Pair;

public class MainCtrl {

    private Stage primaryStage;

    private Scene overviewScene;
    private OverviewCtrl overviewCtrl;

    /**
     * Initializes the Primary stage.
     * @param serverUtils dependency injection of serverUtils
     * @param primaryStage Primary stage
     * @param overview Overview scene
     */
    public void initialize(ServerUtils serverUtils, Stage primaryStage,
                           Pair<OverviewCtrl, Parent> overview) {
        this.primaryStage = primaryStage;
        this.overviewCtrl = overview.getKey();
        this.overviewScene = new Scene(overview.getValue());
        showOverview();
        loadNotes();
        overviewCtrl.showNoteListener();
        primaryStage.show();

        overviewCtrl.searchBarListener();
        overviewCtrl.setupSearchConfig();
        overviewCtrl.searchConfigBoxListener();

        if(serverUtils.getNotes().isEmpty()) {
            overviewCtrl.addNote(); //if the server is empty and client opens, make a default note.
        }else{
            overviewCtrl.setDefaultSelect();
        }
        new Thread(new AutoSaver(overviewCtrl)).start();
    }

    /**
     * Sets the scene of the primary stage to the Overview scene.
     */
    public void showOverview() {
        primaryStage.setScene(overviewScene);
    }

    /**
     * Loads notes from the DB into the Overview scene.
     */
    public void loadNotes() {
        overviewCtrl.loadNotes();
    }

    /**
     * Prints message stating that the 'Set Text' button has been clicked.
     * (For testing purposes; this can be edited/removed later.)
     */
    public void updatedNote() {
        System.out.println("Test html input inserted.");
    }
}
