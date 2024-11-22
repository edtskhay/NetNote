package client;

import client.scenes.MainCtrl;
import client.scenes.MainScreenCrtl;
import client.utils.ServerUtils;
import com.google.inject.Injector;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.util.Pair;

import java.io.IOException;
import java.net.URL;

import static com.google.inject.Guice.createInjector;


public class MainScreen extends Application {

    private static final Injector INJECTOR = createInjector(new MyModule());
    private static final MyFXML FXML = new MyFXML(INJECTOR);

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws IOException {


        ServerUtils serverUtils = INJECTOR.getInstance(ServerUtils.class);

        Pair<MainScreenCrtl, Parent> screen = FXML.load(MainScreenCrtl.class, "client", "scenes", "mainScene.fxml");
        MainCtrl mainCtrl = INJECTOR.getInstance(MainCtrl.class);
        mainCtrl.initialize(stage, screen);

        /*
        FXMLLoader loader = new FXMLLoader();

        loader.setLocation(MainScreen.class.getClassLoader().getResource("client/scenes/mainScene.fxml"));

        Parent root = loader.load();

        Scene scene = new Scene(root);

        stage.setTitle("FXML Example");
        stage.setScene(scene);
        stage.show();
        */

    }
}
