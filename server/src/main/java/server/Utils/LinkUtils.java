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
    public static Note findReplace(Note note, String find, String replace) {
        note.setNoteText(
                note.getNoteText().replace(find, replace));
        return note;
    }
}
