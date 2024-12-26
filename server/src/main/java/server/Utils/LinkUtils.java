package server.Utils;

import commons.Note;

import java.util.ArrayList;

public class LinkUtils {

    public static ArrayList<Note> findReplace(ArrayList<Note> notes, String find, String replace) {
        for (int i = 0; i < notes.size(); i++) {
            notes.get(i).setNoteText(
                notes.get(i).getNoteText().replace(find, replace));
        }
        return notes;
    }
}
