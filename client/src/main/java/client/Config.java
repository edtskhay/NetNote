package client;

import commons.Collection;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

public class Config {

    private List<ClientCollection> collections;
    private Locale locale;
    private int defaultCollectionNumber = 0;

    public Config() {}

    public static Config create(){
        Config c = new Config();
        c.collections = new ArrayList<>();
        c.locale = new Locale("en", "US");
        return c;
    }

    public List<ClientCollection> getCollections() {
        return collections;
    }

    public void setLanguage(Locale locale) {
        this.locale = locale;
    }
    public Locale getLanguage() {
        return locale;
    }

    /**
     * Checks if the default collection is configured properly
     * @return True iff there exists one default collection
     */
    public boolean properDefault() {
        int defaults = 0;
        for (ClientCollection collection : collections) {
            if (collection.defaultCollection()) {
                defaultCollectionNumber = collections.indexOf(collection);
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

    /**
     * Getter for the default collection
     * @return The collection marked as default
     */
    public ClientCollection returnDefaultCollection() {
        ClientCollection defaultCollection = collections.get(defaultCollectionNumber);
        if (defaultCollection.defaultCollection()) {
            return defaultCollection;
        }
        else {
            if (properDefault()) {
                return collections.get(defaultCollectionNumber);
            }
            else {
                throw new IndexOutOfBoundsException("Duplicate defaults");
            }
        }
    }

    public void setDefaultCollectionByURL(String someURL) {
        if (this.hasCollectionByURL(someURL)) {
            ArrayList<ClientCollection> collections1 = new ArrayList<>(collections);
            ClientCollection newDefault = returnCollectionByURL(someURL);
            collections1.set(defaultCollectionNumber, collections.get(defaultCollectionNumber).partialCopy(false));
            defaultCollectionNumber = collections.indexOf(newDefault);
            collections1.set(defaultCollectionNumber, newDefault.partialCopy(true));
            collections = collections1;
        }
        else throw new IllegalArgumentException();
    }

    public void setCollections(List<ClientCollection> collections) {
        this.collections = collections;
    }

    public void addCollection(ClientCollection collection) {
        this.collections.add(collection);
    }

    public boolean hasCollection(ClientCollection someCollection){
        for (ClientCollection collection: collections)
            if (collection.equals(someCollection))
                return true;
        return false;
    }

    public ClientCollection returnCollectionByURL(String someURL) {
        for (ClientCollection collection : collections) {
            if (collection.fullURL().equals(someURL)) {
                return collection;
            }
        }
        throw new IllegalArgumentException();
    }

    public boolean hasCollectionByURL(String someURL){
        for (String url: collections.stream().map(ClientCollection::fullURL).toList())
            if (url.equals(someURL))
                return true;
        return false;
    }

    /**
     * Deletes a collection by its URL,
     * throws an IllegalArgumentException if no such collection is found
     *
     * @param someURL The URL of the collection to be deleted
     */
    public void deleteCollectionByURL(String someURL) {
        for (ClientCollection collection : collections) {
            if (collection.fullURL().equals(someURL)){
                collections.remove(collection);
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
    public void deleteCollection(ClientCollection someCollection){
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
     * This is a thing for making the first available collection the default one;
     * I intended this for when we have more/less than 1 default collection,
     * but ideally should never be called
     */
    public void extremeDefaultMeasure() {
        if (collections.isEmpty()) {
            return;
        }
        List<ClientCollection> newCollections = new ArrayList<>();

        ClientCollection first = collections.getFirst();
        newCollections.add(first.partialCopy(true));
        for (int i = 1; i < collections.size(); i++) {
            newCollections.add(collections.get(i).partialCopy(false));
        }
        collections = newCollections;
    }
}
