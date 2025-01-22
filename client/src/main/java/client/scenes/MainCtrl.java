package client.scenes;

import client.utils.LanguageUtils;
import client.utils.ServerUtils;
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

    private Scene contrastScene;
//    private OverviewCtrl contrastCtrl;

    /**
     * Initializes the Primary stage.
     * @param languageutils dependency injection for languageUtils
     * @param serverUtils  dependency injection of serverUtils
     * @param primaryStage Primary stage
     * @param overview     Overview scene
     * @param collections  Collections scene
     * @param highContrast High Contrast scene
     */
    public void initialize(LanguageUtils languageutils, ServerUtils serverUtils, Stage primaryStage,
                           Pair<OverviewCtrl, Parent> overview,
                           Pair<CollectionsCtrl, Parent> collections,
                           Pair<OverviewCtrl, Parent> highContrast) {
        this.primaryStage = primaryStage;
        this.overviewCtrl = overview.getKey();
        this.overviewScene = new Scene(overview.getValue());
        this.collectionsCtrl = collections.getKey();
        this.collectionsScene = new Scene(collections.getValue());
        //this.contrastScene = new Scene(overview.getValue());
        this.contrastScene = new Scene(highContrast.getValue());
        //this.contrastCtrl = overview.getKey();

        if (overviewCtrl.getIsHighContrast()){
            showHighContrast();
            //showOverview();
            //contrastCtrl.setup();
        } else {
            showOverview();
        }

        //showOverview();
        overviewCtrl.setup();
        primaryStage.show();
        setupShortcuts();

        collectionStage = new Stage();
        collectionStage.initModality(Modality.APPLICATION_MODAL);
        collectionStage.setOnCloseRequest(_ -> {
            overviewCtrl.setupCollectionsSelect();
        });

//        primaryStage.setOnCloseRequest(_ -> {
//            overviewCtrl.writeConfig();
//        });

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
        collectionsCtrl.setup();
        collectionStage.show();
    }

    /**
     * Set the scene of the primary stage to High-contrast scene.
     */
    public void showHighContrast() {
        primaryStage.setScene(contrastScene);
    }



    //region Shortcuts

    /**
     * Sets up the keyboard shortcuts for the Overview scene.
     * Shortcuts:
     * - ESC -> sets input focus to the search bar
     * - Ctrl + N -> creates new note
     * - Ctrl + D -> delete selected note
     * - Ctrl + R -> refresh notes list
     * - Ctrl + S -> save current note
     * - Ctrl + Shift + . -> go to next note in the list
     * - Ctrl + Shift + , -> go to the previous note in the list
     * - Ctrl + Shift + C -> open edit collections window
     */
    public void setupShortcuts() {
        Scene currentScene;
        if (overviewCtrl.getIsHighContrast()){
            currentScene = contrastScene;
        } else {
            currentScene = overviewScene;
        }
        currentScene.addEventFilter(KeyEvent.KEY_PRESSED, keyEvent -> {
            searchShortcut(keyEvent);
            newNoteShortcut(keyEvent);
            nextNoteShortcut(keyEvent);
            prevNoteShortcut(keyEvent);
            deleteNoteShortcut(keyEvent);
            refreshShortcut(keyEvent);
            saveShortcut(keyEvent);
            editCollectionsShortcut(keyEvent);
            // TODO switch to next/previous available collection:
            // - Ctrl + Shift + L -> switch to next available collection
            // - Ctrl + Shift + K -> switch to the previous available collection
        });
    }

    /**
     * Handles shortcut to set input focus on search bar.
     * Shortcut = ESC
     * @param keyEvent Key pressed.
     */
    public void searchShortcut(KeyEvent keyEvent) {
        if (keyEvent.getCode() == KeyCode.ESCAPE) {
            System.out.println("Key pressed: " + keyEvent.getCode());
            keyEvent.consume();
            overviewCtrl.focusOnSearch();
        }
    }

    /**
     * Handles shortcut to create a new note.
     * Shortcut = Ctrl + N
     * @param keyEvent Key pressed.
     */
    public void newNoteShortcut(KeyEvent keyEvent) {
        final KeyCombination newNoteKC = new KeyCodeCombination(KeyCode.N,
                KeyCombination.CONTROL_DOWN);
        if (newNoteKC.match(keyEvent)) {
            System.out.println("Key Pressed: " + newNoteKC);
            keyEvent.consume();
            overviewCtrl.addNote();
        }
    }

    /**
     * Handles shortcut to select next note in the list (if any).
     * Shortcut = Ctrl + Shift + .
     * @param keyEvent Key pressed.
     */
    public void nextNoteShortcut(KeyEvent keyEvent) {
        final KeyCombination nextNoteKC = new KeyCodeCombination(KeyCode.PERIOD,
                KeyCombination.CONTROL_DOWN, KeyCombination.SHIFT_DOWN);
        if (nextNoteKC.match(keyEvent)) {
            System.out.println("Key Pressed: " + nextNoteKC);
            keyEvent.consume();
            overviewCtrl.goToNextNote();
        }
    }

    /**
     * Handles shortcut to select previous note in the list (if any).
     * Shortcut = Ctrl + Shift + ,
     * @param keyEvent Key pressed.
     */
    public void prevNoteShortcut(KeyEvent keyEvent) {
        final KeyCombination prevNoteKC = new KeyCodeCombination(KeyCode.COMMA,
                KeyCombination.CONTROL_DOWN, KeyCombination.SHIFT_DOWN);
        if (prevNoteKC.match(keyEvent)) {
            System.out.println("Key Pressed: " + prevNoteKC);
            keyEvent.consume();
            overviewCtrl.goToPreviousNote();
        }
    }

    /**
     * Handles shortcut to open the 'Edit Collections' window.
     * Shortcut = Ctrl + Shift + C
     * @param keyEvent Key pressed.
     */
    public void editCollectionsShortcut(KeyEvent keyEvent) {
        final KeyCombination collectionsKC = new KeyCodeCombination(KeyCode.C,
                KeyCombination.CONTROL_DOWN, KeyCombination.SHIFT_DOWN);
        if (collectionsKC.match(keyEvent)) {
            System.out.println("Key Pressed: " + collectionsKC);
            keyEvent.consume();
            showCollections();
        }
    }

    /**
     * Handles shortcut to delete currently selected note (if any).
     * Shortcut = Ctrl + Shift + D
     * @param keyEvent Key pressed.
     */
    public void deleteNoteShortcut(KeyEvent keyEvent) {
        final KeyCombination deleteNoteKC = new KeyCodeCombination(KeyCode.D,
                KeyCombination.CONTROL_DOWN);
        if (deleteNoteKC.match(keyEvent)) {
            System.out.println("Key Pressed: " + deleteNoteKC);
            keyEvent.consume();
            overviewCtrl.delete();
        }
    }

    /**
     * Handles shortcut to refresh the list of notes.
     * Shortcut = Ctrl + R
     * @param keyEvent Key pressed.
     */
    public void refreshShortcut(KeyEvent keyEvent) {
        final KeyCombination refreshKC = new KeyCodeCombination(KeyCode.R,
                KeyCombination.CONTROL_DOWN);
        if (refreshKC.match(keyEvent)) {
            System.out.println("Key Pressed: " + refreshKC);
            keyEvent.consume();
            overviewCtrl.loadNotes();
        }
    }

    /**
     * Handles shortcut to save current note.
     * Shortcut = Ctrl + S
     * @param keyEvent Key pressed.
     */
    public void saveShortcut(KeyEvent keyEvent) {
        final KeyCombination saveKC = new KeyCodeCombination(KeyCode.S,
                KeyCombination.CONTROL_DOWN);
        if (saveKC.match(keyEvent)) {
            System.out.println("Key Pressed: " + saveKC);
            keyEvent.consume();
            overviewCtrl.save();
        }
    }


    public Stage getPrimaryStage(){
        return this.primaryStage;
    }

    public void saveCollection(String title, String clientName){
        overviewCtrl.saveCollection(title, clientName);
        collectionStage.close();
    }
    public void makeCollectionDefault(String title, String clientName){
        overviewCtrl.makeCollectionDefault(title, clientName);
        collectionStage.close();
    }

    //endregion
}
