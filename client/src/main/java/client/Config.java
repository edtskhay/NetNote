package client;

import commons.Collection;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Config {

    private List<ClientCollection> collections;

    public Config() {}

    public static Config create(){
        Config c = new Config();
        c.collections = new ArrayList<>();
        return c;
    }

    public List<ClientCollection> getCollections() {
        return collections;
    }

    /**
     * Checks if the default collection is configured properly
     * @return True iff there exists one default collection
     */
    public boolean properDefault() {
        int defaults = 0;
        for (ClientCollection collection : collections) {
            if (collection.defaultCollection()) {
                defaults++;
                if (defaults > 1) {
                    return false;
                }
            }
        }
        if (defaults == 0) {
            return false;
        }
        return true;
    }

    public void setCollections(ArrayList<ClientCollection> collections) {
        this.collections = collections;
    }

    public void addCollection(ClientCollection collection) {
        this.collections.add(collection);
    }

    public boolean hasCollection(Collection someCollection){
        for (ClientCollection collection: collections)
            if (collection.equals(someCollection))
                return true;
        return false;
    }

    public boolean hasCollectionByURL(String someURL){
        for (String url: collections.stream().map(ClientCollection::getURL).toList())
            if (url.equals(someURL))
                return true;
        return false;
    }

    /**
     * Deletes a collection by its server-side URL,
     * throws an IllegalArgumentException if no such collection is found
     *
     * @param secondaryURL The URL of the collection to be deleted
     */
    public void deleteCollectionByURL(String secondaryURL) {
        for (String URL: collections.stream().map(ClientCollection::secondaryURL).toList()) {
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
     * @param someCollection The collection to be deleted
     */
    public void deleteCollection(Collection someCollection){
        for (ClientCollection collection: collections){
            if (collection.equals(someCollection)){
                collections.remove(collection);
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

    /**
     * This is a thing for making the first available collection the default one
     * I intended this for when we have more/less than 1 default collection,
     * But ideally should never be called
     */
    public void extremeDefaultMeasure() {
        if (collections.isEmpty()) {
            return;
        }

        ClientCollection first = collections.getFirst();
        collections.set(0, first.partialCopy(true));
        for (int i = 1; i < collections.size(); i++) {
            collections.set(i, collections.get(i).partialCopy(false));
        }
    }
}
