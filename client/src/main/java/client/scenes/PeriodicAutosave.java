package client.scenes;

import javafx.application.Platform;

public class PeriodicAutosave implements Runnable {

    private final OverviewCtrl noteHolder;
    private final int timeInterval;

    /**
     * Constructor for periodic autosave
     * @param noteHolder instance of overviewCtrl
     */
    public PeriodicAutosave(OverviewCtrl noteHolder) {
        this.noteHolder = noteHolder;
        this.timeInterval = 5000;
    }

    /**
     * Runnable runs a save unconditonally every timeInterval seconds.
     * Also prints a note on when the save was performed.
     */
    @Override
    public void run() {
        while(true) {
            try {
                Thread.sleep(timeInterval);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            if(noteHolder.verifyContentTitleSave()){
                Platform.runLater(noteHolder::save);
                System.out.println("Autosave completed (periodic) at "
                        + java.time.LocalDateTime.now());
            }
        }
    }



}