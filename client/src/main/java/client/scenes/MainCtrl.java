package client.scenes;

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
     * @param primaryStage Primary stage
     * @param overview Overview scene
     */
    public void initialize(Stage primaryStage, Pair<OverviewCtrl, Parent> overview) {
        this.primaryStage = primaryStage;
        this.overviewCtrl = overview.getKey();
        this.overviewScene = new Scene(overview.getValue());
        showOverview();
        loadNotes();
        overviewCtrl.showNoteListener();
        primaryStage.show();
        overviewCtrl.addNote();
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
