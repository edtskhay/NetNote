package client.utils;

import client.scenes.OverviewCtrl;
import javafx.application.Platform;

public class PeriodicAutosaveUtils implements Runnable {

    private final OverviewCtrl noteHolder;
    private final int timeInterval;

    /**
     * Constructor for periodic autosave
     * @param noteHolder instance of overviewCtrl
     */
    public PeriodicAutosaveUtils(OverviewCtrl noteHolder) {
        this.noteHolder = noteHolder;
        this.timeInterval = 5000;
    }

    /**
     * Runnable runs a save unconditionally every timeInterval seconds.
     * Also prints a note on when the save was performed.
     */
    @Override
    public void run() {
        while (true) {
            try {
                Thread.sleep(timeInterval);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            if(noteHolder.verifyContentTitleSave() && !noteHolder.getTitleEditing()){
                Platform.runLater(noteHolder::save);
            }
        }
    }



}