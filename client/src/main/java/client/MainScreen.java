package client;

import com.google.inject.Injector;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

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
        FXMLLoader fxml = new FXMLLoader();
        fxml.setLocation(getLocation( " client / example . fxml " ));
        Scene scene = new Scene(fxml.load());
        stage.setScene (scene);
        stage.show();
    }
    private static URL getLocation (String path ) {
        return MainScreen.class.getClassLoader().getResource ( path );
    }
}
