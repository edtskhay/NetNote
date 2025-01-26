package client.utils;

import commons.Note;
import javafx.collections.ObservableList;
import javafx.scene.control.CheckBox;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;

public class TagUtils {

    /**
     * takes a String of tags for example
     * #cool#stuff#coolstuff
     * and turns it to a list
     * @param tags the string of tags
     * @return the tags in a list form
     */
    public List<String> tagsToList(String tags){
        ArrayList<String> result = new ArrayList<>();
        Scanner s = new Scanner(tags);
        s.useDelimiter("#");
        while (s.hasNext()) {
            result.add(s.next());
        }
        return result;
    }

    /**
     * take a list of tags and return them as a string
     * @param tags a list of tags
     * @return a string like #tag1#tag2...
     */
    public String listToTags(List<String> tags){
        String result = "";
        for (int i = 0; i < tags.size(); i++) {
            result += "#"+tags.get(i);
        }
        return result+"#";
    }


    public List<String> findTags(String text){
        ArrayList<String> result = new ArrayList<String>();
        Scanner s = new Scanner(text);
        s.useDelimiter("#");
        while (s.hasNext()) {
            String currentWord = s.next();
            if (!Character.isWhitespace(currentWord.charAt(0))) {
                Scanner tagScanner = new Scanner(currentWord);
                result.add(tagScanner.next());
            }
        }
        try {
            if (text.charAt(0) != '#' || Character.isWhitespace(text.charAt(1))) {
                result.remove(0);
            }
        }
        catch (IndexOutOfBoundsException e) {

        }
        return result;
    }

    public List<String> findTags(ArrayList<Note> notes) {
        List<String> result = new ArrayList<>();
        for (int i = 0; i < notes.size(); i++) {
            result.addAll(findTags(notes.get(i).getNoteText()));
        }
        return new ArrayList<>(new HashSet<>(result));
    }

    public ArrayList<Note> getFilteredNotes(ObservableList<Note> items, ArrayList<CheckBox> tags) {
        ArrayList<String> filters = new ArrayList<>();
        ArrayList<Note> arr = new ArrayList<>(items);

        for (CheckBox tag : tags) {
            if (tag.isSelected()) {
                filters.add(tag.getText());
            }
        }
        for (int i = 0; i < arr.size(); i++) {
            for (String filter : filters) {
                if (!arr.get(i).getTags().contains(filter)) {
                    arr.remove(i);
                    i--;
                    break;
                }
            }
        }
        return arr;
    }
}
