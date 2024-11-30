package client.scenes;

import javafx.application.Platform;

public class AutoSaver implements Runnable {

    private final OverviewCtrl noteHolder;

    /**
     * standart constractor
     * @param noteHolder will have the save function called on it
     */
    public AutoSaver(OverviewCtrl noteHolder) {
        this.noteHolder = noteHolder;
    }

    /**
     * save the note if condtions are right evrey 5 secondes
     */
    @Override
    public void run() {
        while (true) {
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            Platform.runLater(() -> {
                if (noteHolder.shouldSave()) noteHolder.save();
            });
        }
    }
}
