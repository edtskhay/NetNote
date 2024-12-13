package client.scenes;

import javafx.application.Platform;

public class PeriodicAutosave implements Runnable {

    private final OverviewCtrl noteHolder;
    private final int timeInterval;

    /**
     * Standard constructor
     * @param noteHolder will have the save function called on it
     */
    public PeriodicAutosave(OverviewCtrl noteHolder) {
        this.noteHolder = noteHolder;
        this.timeInterval = 5000;
    }

    /**
     * We save the note periodicially every 7 seconds
     */
    @Override
    public void run() {
        while(true) {
            try {
                Thread.sleep(timeInterval);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            Platform.runLater(noteHolder::save);
            System.out.println("Autosave completed (periodic) at " + java.time.LocalDateTime.now());
        }
    }



}