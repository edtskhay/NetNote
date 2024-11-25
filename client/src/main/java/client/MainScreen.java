package client;

import client.scenes.MainCtrl;
import client.scenes.MainScreenCrtl;
import client.utils.ServerUtils;
import com.google.inject.Injector;
import javafx.application.Application;
import javafx.scene.Parent;

import javafx.stage.Stage;
import javafx.util.Pair;

import java.io.IOException;


import static com.google.inject.Guice.createInjector;


public class MainScreen extends Application {

    private static final Injector INJECTOR = createInjector(new MyModule());
    private static final MyFXML FXML = new MyFXML(INJECTOR);

    /**
     * a normal main method
     * @param args arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * start the process of setting up the scene
     * @param stage primary stage
     * @throws IOException if the file does not exist
     */
    @Override
    public void start(Stage stage) throws IOException {
        ServerUtils serverUtils = INJECTOR.getInstance(ServerUtils.class);
//        Pair<MainScreenCrtl, Parent> screen = FXML.load(MainScreenCrtl.class,
//                "client", "scenes", "mainScene.fxml");
//        MainCtrl mainCtrl = INJECTOR.getInstance(MainCtrl.class);
//        mainCtrl.initialize(stage, screen);
        var overview = FXML.load(OverviewCtrl.class, "client", "scenes", "overview.fxml");
        var main = INJECTOR.getInstance(MainOverviewCtrl.class);
        main.initialize(stage, overview);
    }
}
