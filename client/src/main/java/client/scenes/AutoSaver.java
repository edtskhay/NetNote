package client.scenes;

import javafx.application.Platform;

public class AutoSaver implements Runnable {

    private OverviewCtrl noteHolder;

    public AutoSaver(OverviewCtrl noteHolder) {
        this.noteHolder = noteHolder;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        Platform.runLater(() -> {
            if(true) noteHolder.save();
        });
    }
}
