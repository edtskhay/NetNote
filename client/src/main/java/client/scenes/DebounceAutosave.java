package client.scenes;

import java.util.Timer;
import java.util.TimerTask;
import javafx.application.Platform;

public class DebounceAutosave implements Runnable {

    private final OverviewCtrl noteHolder;
    private final int timeDelay;
    private Timer debounceTimer;

    /**
     * Constructor for DebounceAutosave.
     * @param noteHolder
     */
    public DebounceAutosave(OverviewCtrl noteHolder) {
        this.noteHolder = noteHolder;
        this.timeDelay = 1000; // debounce delay will be 1 second
        debounceTimer = new Timer();
    }

    /**
     * Runnable method for class DebounceAutosave, performs an autosave on the condition that
     * one of the 3 fields are typed in. If not, debounce isnt activated.
     */
    @Override
    public void run() {
        while(true) {
            try {
                if (noteHolder.isContentTyped() ||
                        noteHolder.isTitleTyped() ||
                        noteHolder.isTagTyped()) {
                    this.setDebounceDelay();
                    noteHolder.setContentTyped(false);
                    noteHolder.setTitleTyped(false);
                    noteHolder.setTagTyped(false);
                }
                Thread.sleep(100); //doesnt work without this
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /**
     * Cancel previous, whether existing or not, task, if timer has the ability to reach
     * the end, save is performed, if not next timer will attempt to save.
     */
    public void setDebounceDelay() {
        debounceTimer.cancel();
        debounceTimer = new Timer();
        debounceTimer.schedule(new TimerTask(){
            @Override
            public void run() {
                if(noteHolder.verifyTitleSave()){
                    Platform.runLater(noteHolder::save);
                    System.out.println("Autosave completed (debounce) at "
                            + java.time.LocalDateTime.now());
                }
            }
        }, timeDelay);
    }

}
