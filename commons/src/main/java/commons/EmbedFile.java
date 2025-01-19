package commons;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.Arrays;
import java.util.Objects;

@Entity
public class EmbedFile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long fileId;

    private String fileName;

    @JdbcTypeCode(SqlTypes.BLOB)
    private byte[] file;

    @ManyToOne
    @JoinColumn(name = "NOTE_ID", nullable = false)
    private Note note;

    @ManyToOne
    @JoinColumn(name = "COLLECTION_ID", nullable = false)
    private Collection collection;

    @SuppressWarnings("unused")
    public EmbedFile() {
    }

    public EmbedFile(String fileName, byte[] file, Note note, Collection collection) {
        this.fileName = fileName;
        this.file = file;
        this.note = note;
        this.collection = collection;
    }

    // test only constructor
    public EmbedFile(String fileName, byte[] file, Note note, Collection collection, long fileId) {
        this.fileName = fileName;
        this.file = file;
        this.note = note;
        this.collection = collection;
        this.fileId = fileId;
    }

    public long getFileId() {
        return fileId;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public byte[] getFile() {
        return file;
    }

    public Note getNote() {
        return note;
    }

    public Collection getCollection() {
        return collection;
    }

    @Override
    public String toString() {
        return "EmbedFile{" +
            "fileId=" + fileId +
            ", fileName='" + fileName + '\'' +
            ", note=" + note +
            ", collection=" + collection +
            '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EmbedFile embedFile = (EmbedFile) o;
        return
            Objects.equals(fileName, embedFile.fileName) &&
            Objects.deepEquals(file, embedFile.file) &&
            Objects.equals(note, embedFile.note) &&
            Objects.equals(collection, embedFile.collection);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fileName, Arrays.hashCode(file), note, collection);
    }
}
