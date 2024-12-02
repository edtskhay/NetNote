package commons;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Collection {

    @Id
    private String secondaryURL;
    @OneToMany
    private List<Note> notes;

    public Collection() {}

    public Collection(String secondaryURL) {
        this.secondaryURL = secondaryURL;
        this.notes = new ArrayList<>();
    }

}
