package commons;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

public class Config {
    private List<String> collections;
    private Locale locale;

    public Config() {}

    public static Config create(){
        Config c = new Config();
        c.collections = new ArrayList<>();
        c.locale = new Locale("en", "US");
        return c;
    }

    public List<String> getCollections() {
        return collections;
    }

    public void setLanguage(Locale locale) {
        this.locale = locale;
    }
    public Locale getLanguage() {
        return locale;
    }

    public void setCollections(ArrayList<Collection> collections) {
        this.collections = collections.stream().map(Collection::getURL).toList();
    }

    public void setCollectionsByURL(ArrayList<String> collections){
        this.collections = collections;
    }

    public void addCollection(Collection collection) {
        this.collections = new ArrayList<>(collections);
        this.collections.add(collection.getURL());
    }
    
    public void addCollectionByURL(String secondaryURL){
        this.collections = new ArrayList<>(collections);
        this.collections.add(secondaryURL);
    }

    public boolean hasCollection(Collection collection){
        for(String URL: collections)
            if (URL.equals(collection.getURL()))
                return true;
        return false;
    }

    public boolean hasCollectionByURL(String secondaryURL){
        return collections.contains(secondaryURL);
    }

    /**
     * Deletes a collection by its server-side URL,
     * throws an IllegalArgumentException if no such collection is found
     *
     * @param secondaryURL The URL of the collection to be deleted
     */
    public void deleteCollectionByURL(String secondaryURL) {
        for (String URL: collections) {
            if (URL.equals(secondaryURL)){
                collections.remove(URL);
                return;
            }
        }
        throw new IllegalArgumentException("Trying to delete a non-existent collection URL");
    }

    /**
     * Deletes a provided collection from config
     * throws an IllegalArgumentException if no such collection is found
     *
     * @param collection The collection to be deleted
     */
    public void deleteCollection(Collection collection){
        for (String URL: collections){
            if (URL.equals(collection.getURL())){
                collections.remove(URL);
                return;
            }
        }
        throw new IllegalArgumentException("Trying to delete a non-existent collection");
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Config config = (Config) o;
        return Objects.equals(collections, config.collections);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(collections);
    }

    public String toString() {
        String res = "[ ";
        for (int i = 0; i < collections.size(); i++) {
            res += collections.get(i);
            if(i != collections.size() - 1)
                res += ", ";
        }
        res += " ]";
        return res;
    }
}
