package client;

import client.scenes.CollectionsCtrl;
import client.scenes.MainCtrl;
import client.scenes.OverviewCtrl;
import client.utils.ConfigUtils;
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

        try{
            primaryStage = stage;

            ServerUtils serverUtils = INJECTOR.getInstance(ServerUtils.class);
            LanguageUtils languageUtils = INJECTOR.getInstance(LanguageUtils.class);
            ResourceBundle languageBundle = ResourceBundle
                    .getBundle("language", ConfigUtils.readConfig().getLanguage());

            if (!serverUtils.isServerAvailable()) {
                String msg = "Server needs to be started before the client,"
                        +" but it does not seem to be available. Shutting down.";
                System.err.println(msg);

                System.exit(1);
                //Added a system exit in order to actually have the application shut down.
            }

            Pair<OverviewCtrl, Parent> overview =
                    FXML.load(OverviewCtrl.class,
                            languageBundle, "client", "scenes", "overview.fxml");
            Pair<CollectionsCtrl, Parent> collections =
                    FXML.load(CollectionsCtrl.class,
                            languageBundle, "client", "scenes", "collections.fxml");
            Pair<OverviewCtrl, Parent> highContrast =
                    FXML.load(OverviewCtrl.class,
                            languageBundle, "client", "scenes", "highContrast.fxml");

            MainCtrl main = INJECTOR.getInstance(MainCtrl.class);
            main.initialize(languageUtils, serverUtils, primaryStage, overview, collections, highContrast);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    /**
     * Reloader for application FXML, mainly used right now for language swapping and highContrast
     * @param locale
     */
    public static void reload(Locale locale){

        ServerUtils serverUtils = INJECTOR.getInstance(ServerUtils.class);
        LanguageUtils languageUtils = INJECTOR.getInstance(LanguageUtils.class);
        languageUtils.swapLanguage(locale);
        ResourceBundle resourceBundle =
                ResourceBundle.getBundle("language", languageUtils.getLocale());

        Pair<OverviewCtrl, Parent> overview =
                FXML.load(OverviewCtrl.class,
                        resourceBundle, "client", "scenes", "overview.fxml");
        Pair<CollectionsCtrl, Parent> collections =
                FXML.load(CollectionsCtrl.class,
                        resourceBundle, "client", "scenes", "collections.fxml");
        Pair<OverviewCtrl, Parent> highContrast =
                FXML.load(OverviewCtrl.class,
                        resourceBundle, "client", "scenes", "highContrast.fxml");

        MainCtrl main = INJECTOR.getInstance(MainCtrl.class);
        main.initialize(languageUtils, serverUtils, primaryStage, overview, collections, highContrast);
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
