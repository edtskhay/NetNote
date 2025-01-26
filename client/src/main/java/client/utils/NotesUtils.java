package client.utils;

import commons.Note;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.List;

public class NotesUtils {

    public List<Note> searchNotes(List<Note> notes, String text, String configString,
                             String allChoice, String titleChoice, String contentChoice) {
        List<Note> filteredList = new ArrayList<>();
        if (configString.equals(allChoice)) {
            filteredList = notes.stream().filter
                    (n -> n.getNoteTitle().toLowerCase().
                            contains(text.toLowerCase()) || n.getNoteText().toLowerCase().contains(text.toLowerCase())).toList();
        } else if (configString.equals(titleChoice)) {
            filteredList = notes.stream().filter
                    (n -> n.getNoteTitle().toLowerCase().
                            contains(text.toLowerCase())).toList();
        } else if (configString.equals(contentChoice)) {
            filteredList = notes.stream().filter
                    (n -> n.getNoteText().toLowerCase().
                            contains(text.toLowerCase())).toList();
        }
        return filteredList;
    }

    public List<Long> getNoteFileMetadata(File file) throws IOException {
        List<Long> metadata;
        BasicFileAttributes attributes = Files.readAttributes(Paths.get(
                file.getAbsolutePath()), BasicFileAttributes.class);

        metadata = new ArrayList<>();
        metadata.add(attributes.creationTime().toMillis());
        metadata.add(attributes.lastModifiedTime().toMillis());
        metadata.add(attributes.lastAccessTime().toMillis());
        return metadata;
    }

    public byte[] getFileBytes(File file) throws IOException {
        return Files.readAllBytes(file.toPath());
    }
}
