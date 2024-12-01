package commons;

import jakarta.persistence.Id;

import java.util.ArrayList;
import java.util.List;

public class Collection {

    @Id
    String secondaryURL;
    List<String> notesIds;

    public Collection(String secondaryURL) {
        this.secondaryURL = secondaryURL;
        this.notesIds = new ArrayList<>();
    }

}
