package client;

import jakarta.inject.Inject;
import javafx.concurrent.Worker;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.web.WebView;
import netscape.javascript.JSObject;

public class OverviewCtrl {

    @FXML
    private Label windowLabel;
    @FXML
    private TextField searchBar;
    @FXML
    private Button addBtn;
    @FXML
    private Button removeBtn;
    @FXML
    private Button reloadBtn;
    @FXML
    private Label noteTitle;
    @FXML
    private TextArea textArea;
    @FXML
    private Button updateNote;
    @FXML
    private WebView webView;

    private MainOverviewCtrl main;

    @Inject
    public OverviewCtrl(MainOverviewCtrl main) {
        this.main = main;
    }

    public void updateHtml() {
        var e = webView.getEngine();

        // you can embed CSS formatting directly in the HTML or point to a local file
        // e.setUserStyleSheetLocation("file:///path/to/your/formats.css");

        var curText = textArea.getText();
        e.loadContent(curText);

        // wait for the page loading to complete
        e.getLoadWorker().stateProperty().addListener((obs, oldState, newState) -> {
            if (newState == Worker.State.SUCCEEDED) {
                var window = (JSObject) e.executeScript("window");
                // make `this` available in JS with the name `ctrl`
                window.setMember("ctrl", this);
            }
        });
    }

    public void updateClicked() {
        textArea.setText("<h1>Test input ...</h1>\n" //
                + "<p>Clicking the 'Set Text' button sets the note text to this html text for now.</p>\n" +
                "<p>Try it out yourself by entering some more html text below:</p>\n" +
                "<p>(It should automatically update the WebView on the right... hopefully)</p>");
        textArea.fireEvent(new KeyEvent(KeyEvent.KEY_RELEASED, "", "", KeyCode.A, false, false, false, false));
        main.updatedNote();
    }
}
