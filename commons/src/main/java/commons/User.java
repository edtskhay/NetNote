package commons;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.CollectionTable;

import java.util.ArrayList;
import java.util.List;

@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    @OneToMany
    @CollectionTable(name="noteToUser")
    private ArrayList<Note> userNotes;

    public User() {
        userNotes = new ArrayList<>();
    }

    public User(Long id) {
        this.userId = id;
        this.userNotes = new ArrayList<>();
    }

    public User(Long id, ArrayList<Note> notes) {
        this.userId = id;
        this.userNotes = notes;
    }

    public String toString() {
        return String.valueOf(this.userId);
    }

    public Long getUserId() {
        return userId;
    }

    public List<Note> getUserNotes(){
        return this.userNotes;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setUserNotes(ArrayList<Note> userNotes) {
        this.userNotes = userNotes;
    }

    public void addUserNotes(ArrayList<Note> userNotes){
        this.userNotes.addAll(userNotes);
    }

    public void addUserNote(Note userNote){
        this.userNotes.add(userNote);
    }

}

