package commons;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.nio.file.attribute.FileTime;
import java.util.*;

@Entity
public class EmbedFile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long fileId;

    private String fileName;

    @JdbcTypeCode(SqlTypes.BLOB)
    private byte[] file;

    @ElementCollection
    private List<Long> metadata;

    @ManyToOne
    @JoinColumn(name = "NOTE_ID", nullable = false)
    private Note note;

    @ManyToOne
    @JoinColumn(name = "COLLECTION_ID", nullable = false)
    private Collection collection;

    @SuppressWarnings("unused")
    public EmbedFile() {
    }

    public EmbedFile(String fileName, byte[] file, Note note, Collection collection, List<Long> metadata) {
        this.fileName = fileName;
        this.file = file;
        this.note = note;
        this.collection = collection;
        this.metadata = metadata;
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

    public void setCollection(Collection collection){
        this.collection = collection;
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

    public String Info() {
        return "Created: " + new Date(metadata.get(0)) +
                "\nModified: " + new Date(metadata.get(1)) +
                "\nAccessed: " + new Date(metadata.get(2));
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

    public void addMetaData(List<Long> metadata) {
        this.metadata = metadata;
    }
    public List<Long> getMetadata() {
        return metadata;
    }
}
