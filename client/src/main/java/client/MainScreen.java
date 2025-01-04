package client;

import client.scenes.CollectionsCtrl;
import client.scenes.MainCtrl;
import client.scenes.OverviewCtrl;
import client.utils.LanguageUtils;
import client.utils.ServerUtils;
import com.google.inject.Injector;
import javafx.application.Application;
import javafx.scene.Parent;

import javafx.stage.Stage;
import javafx.util.Pair;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Locale;
import java.util.ResourceBundle;


import static com.google.inject.Guice.createInjector;


public class MainScreen extends Application {

    private static final Injector INJECTOR = createInjector(new MyModule());
    private static final MyFXML FXML = new MyFXML(INJECTOR);

    private static Stage primaryStage;

    /**
     * a normal main method
     * @param args arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Starts the process of setting up the Primary stage.
     * @param stage primary stage
     * @throws IOException if the FXML file(s) does not exist.
     */
    @Override
    public void start(Stage stage) throws IOException, URISyntaxException {

        LanguageUtils languageUtils = INJECTOR.getInstance(LanguageUtils.class);

        Locale locale = new Locale("en", "US");
        ResourceBundle languageBundle = ResourceBundle.getBundle("language", locale);

        primaryStage = stage;
        bootUp(stage, languageBundle);
    }

    public static void reload(Locale locale){
        ResourceBundle resourceBundle = ResourceBundle.getBundle("language", locale);
        bootUp(primaryStage, resourceBundle);
    }

    private static void bootUp(Stage primaryStage, ResourceBundle languageBundle ) {
        LanguageUtils languageUtils = INJECTOR.getInstance(LanguageUtils.class);

        ServerUtils serverUtils = INJECTOR.getInstance(ServerUtils.class);
        if (!serverUtils.isServerAvailable()) {
            String msg = "Server needs to be started before the client,"
                    +" but it does not seem to be available. Shutting down.";
            System.err.println(msg);

            System.exit(1);
            //Added a system exit in order to actually have the application shut down.
        }

        Pair<OverviewCtrl, Parent> overview =
                FXML.load(OverviewCtrl.class,languageBundle, "client", "scenes", "overview.fxml");
        Pair<CollectionsCtrl, Parent> collections =
                FXML.load(CollectionsCtrl.class, languageBundle, "client", "scenes", "collections.fxml");
        MainCtrl main = INJECTOR.getInstance(MainCtrl.class);
        main.initialize(serverUtils, primaryStage, overview, collections);
    }

    /**
     * Overriding stop() method to ensure application thread actually exits
     * when closing the application window.
     */
    @Override
    public void stop() {
        System.exit(0);
    }
}
