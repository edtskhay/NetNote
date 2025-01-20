package commons;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Entity
public class EmbedFile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long fileId;

    private String fileName;

    @JdbcTypeCode(SqlTypes.BLOB)
    private byte[] file;

    private String metadata;

    @ManyToOne
    @JoinColumn(name = "NOTE_ID", nullable = false)
    private Note note;

    @ManyToOne
    @JoinColumn(name = "COLLECTION_ID", nullable = false)
    private Collection collection;

    @SuppressWarnings("unused")
    public EmbedFile() {
    }

    public EmbedFile(String fileName, byte[] file, Note note, Collection collection, HashMap<String,Object> metadata) {
        this.fileName = fileName;
        this.file = file;
        this.note = note;
        this.collection = collection;
        try {
            this.metadata = new ObjectMapper().writeValueAsString(metadata);
            System.out.println("added:\n"+this.metadata);
        }
        catch (JsonProcessingException e) {
            this.metadata=null;
        }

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

    public void addMetaData(Map<String, Object> metadata) {
        try {
            this.metadata = new ObjectMapper().writeValueAsString(metadata);
            System.out.println("added:\n"+this.metadata);
        }
        catch (JsonProcessingException e) {

        }
    }

    public Map<String, Object> getMetaDataASMap() {
        try {
            //thanks stackoverflow for that typeRef
            TypeReference<HashMap<String,Object>> typeRef = new TypeReference<HashMap<String,Object>>() {};
            return new ObjectMapper().readValue(metadata, typeRef);
        }
        catch (JsonProcessingException e) {
            return null;
        }
    }
    public String getMetadata() {
        return metadata;
    }
}
