package client.scenes;

import client.utils.ServerUtils;
import javafx.event.EventHandler;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.input.KeyEvent;
import javafx.stage.Modality;
import javafx.stage.Stage;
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
     *
     * @param serverUtils  dependency injection of serverUtils
     * @param primaryStage Primary stage
     * @param overview     Overview scene
     * @param collections  Collections scene
     */
    public void initialize(ServerUtils serverUtils, Stage primaryStage,
                           Pair<OverviewCtrl, Parent> overview, Pair<CollectionsCtrl, Parent> collections) {
        this.primaryStage = primaryStage;
        this.overviewCtrl = overview.getKey();
        this.overviewScene = new Scene(overview.getValue());
        this.collectionsCtrl = collections.getKey();
        this.collectionsScene = new Scene(collections.getValue());

        showOverview();
        overviewCtrl.setup();
        primaryStage.show();
        setupShortcuts();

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

    /**
     * Sets up the keyboard shortcuts for the Overview scene.
     * Shortcuts:
     * - ESC -> sets input focus to the search bar
     * - Ctrl + N -> creates new note
     * - Ctrl + Shift + L -> switch to next available collection
     * - Ctrl + Shift + K -> switch to the previous available collection
     * - Ctrl + Shift + . -> go to next note in the list
     * - Ctrl + Shift + , -> go to the previous note in the list
     */
    public void setupShortcuts() {
        overviewScene.addEventFilter(KeyEvent.KEY_PRESSED, new EventHandler<KeyEvent>() {
            final KeyCombination newNoteKC = new KeyCodeCombination(KeyCode.N,
                    KeyCombination.CONTROL_DOWN);
            final KeyCombination nextNoteKC = new KeyCodeCombination(KeyCode.PERIOD,
                    KeyCombination.CONTROL_DOWN, KeyCombination.SHIFT_DOWN);
            @Override
            public void handle(KeyEvent keyEvent) {
                // - ESC -> sets input focus to the search bar
                if (keyEvent.getCode() == KeyCode.ESCAPE) {
                    System.out.println("Key pressed: " + keyEvent.getCode());
                    keyEvent.consume();
                    overviewCtrl.focusOnSearch();
                }
                // - Ctrl + N -> creates new note
                if (newNoteKC.match(keyEvent)) {
                    System.out.println("Key Pressed: " + newNoteKC);
                    keyEvent.consume();
                    overviewCtrl.addNote();
                }
                // - Ctrl + Shift + . -> go to next note in the list
                if (nextNoteKC.match(keyEvent)) {
                    System.out.println("Key Pressed: " + nextNoteKC);
                    keyEvent.consume();

                }
            }
        });
    }
}
