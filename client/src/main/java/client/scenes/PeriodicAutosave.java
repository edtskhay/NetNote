package client.scenes;

import javafx.application.Platform;

public class PeriodicAutosave implements Runnable {

    private final OverviewCtrl noteHolder;
    private final int timeInterval;

    /**
     * standart constractor
     * @param noteHolder will have the save function called on it
     */
    public PeriodicAutosave(OverviewCtrl noteHolder) {
        this.noteHolder = noteHolder;
        this.timeInterval = 5000;
    }

    /**
     * save the note if condtions are right evrey 5 secondes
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
            System.out.println("Autosave completed (periodic).");
        }
    }



}