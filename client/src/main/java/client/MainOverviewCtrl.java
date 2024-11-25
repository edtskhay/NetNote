package client;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.util.Pair;

public class MainOverviewCtrl {

    private Stage primaryStage;

    private Scene overviewScene;

    public void initialize(Stage primaryStage, Pair<OverviewCtrl, Parent> overview) {
        this.primaryStage = primaryStage;
        this.overviewScene = new Scene(overview.getValue());
        showOverview();
        primaryStage.show();
    }

    public void showOverview() {
        primaryStage.setScene(overviewScene);
    }

    public void updatedNote() {
        System.out.println("Test html input inserted.");
    }
}
