package client.scenes;

import client.utils.ServerUtils;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OverviewCtrlTest extends OverviewCtrl {
    public OverviewCtrlTest(ServerUtils server, MainCtrl main) {
        super(server, main);
    }
    public void setText(String text) {
    }

    @Test
    void shouldSaveTestEmptyNote() {
        OverviewCtrl overviewCtrl=new OverviewCtrlTest(null, null);

    }
    @Test
    void shouldSaveTestJustTitle() {

    }
    @Test
    void shouldSaveTestJustText() {

    }
}