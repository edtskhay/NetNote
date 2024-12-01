package client.scenes;

import commons.User;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.util.Pair;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class MainCtrl {

    private Stage primaryStage;

    private Scene overviewScene;
    private OverviewCtrl overviewCtrl;
    private User user; // The user of this application

    /**
     * Initializes the Primary stage.
     * @param primaryStage Primary stage
     * @param overview Overview scene
     */
    public void initialize(Stage primaryStage, Pair<OverviewCtrl, Parent> overview) {
        this.primaryStage = primaryStage;
        this.overviewCtrl = overview.getKey();
        this.overviewScene = new Scene(overview.getValue());
        loadUserInfo();
        showOverview();
        loadNotes();
        overviewCtrl.showNoteListener();
        primaryStage.show();
        overviewCtrl.addNote();
    }

    /**
     * Gets the user by id from a config file, if one exists.
     * Otherwise, creates a new user and writes its id into a user.conf file
     */
    private void loadUserInfo(){
        String configFilePath = "./user.conf";
        File f = new File(configFilePath);
        if (f.isFile()){
            Scanner fileScanner = new Scanner(configFilePath);
            long userId = Long.parseLong(fileScanner.next());
            this.user = new User(userId);
        }
        else{
            this.user = new User();
            try {
                BufferedWriter writer = new BufferedWriter(new FileWriter(configFilePath));
                writer.write(String.valueOf(user.getUserId()));
                writer.flush();
            }
            catch(IOException e){
                System.err.println("Error: Could not write to file " +
                        f.getPath() + ", terminating.");
                System.exit(1);
            }
        }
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
