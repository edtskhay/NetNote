package client.objects;

import commons.Collection;

import java.util.*;

public class Config {

    private List<Collection> collections;
    private Locale locale;
    private String defaultCollectionName;
    private HashMap<String, String> clientNameMap;

    public Config() {
        collections = new ArrayList<Collection>();
        collections.add(new Collection("default"));
        clientNameMap = new HashMap<String, String>();
        clientNameMap.put("default", "Default");
        defaultCollectionName = "default";
        locale = new Locale("en", "US");
    }

    public static Config create(){
        Config c = new Config();
        c.collections = new ArrayList<>();
        c.locale = new Locale("en", "US");
        c.clientNameMap = new HashMap<>();
        return c;
    }


    public List<Collection> getCollections() {
        return collections;
    }

    public void setLanguage(Locale locale) {
        this.locale = locale;
    }
    public Locale getLanguage() {
        return locale;
    }

    public HashMap<String, String> getClientNameMap() {
        return clientNameMap;
    }

    public void setClientNameMap(HashMap<String, String> clientNameMap) {
        this.clientNameMap = clientNameMap;
    }

    public void setCollections(List<Collection> collections) {
        this.collections = collections;
    }

    public void addCollection(Collection collection, String clientName) {
        this.collections.add(collection);
        setCollectionClientName(collection, clientName);
    }

    public boolean hasCollection(Collection someCollection){
        for (Collection collection: collections)
            if (collection.equals(someCollection))
                return true;
        return false;
    }
    public boolean hasCollectionByName(Collection someCollection){
        for (Collection collection: collections)
            if (collection.getName().equals(someCollection.getName()))
                return true;
        return false;
    }

    /**
     * if a collection with that name exist return it else return null
     * @param name
     * @return the collection with said name
     */
    public Collection getCollectionByName(String name){
        for (Collection collection: collections)
            if (collection.getName().equals(name))
                return collection;
        return null;
    }

    public void setDefaultCollectionName(Collection collection){
        this.defaultCollectionName = collection.getName();
    }

    public void setCollectionClientName(Collection collection, String clientName){
        clientNameMap.put(collection.getName(), clientName);
    }

    public String getCollectionClientName(Collection collection){
        return clientNameMap.get(collection.getName());
    }

    public String getDefaultCollectionName(){
        return defaultCollectionName;
    }

    public Collection findDefaultCollection(){
        return getCollectionByName(defaultCollectionName);
    }

    public Collection returnCollectionByURL(String someURL) {
        for (Collection collection : collections) {
            if (collection.getName().equals(someURL)) {
                return collection;
            }
        }
        throw new IllegalArgumentException();
    }

    public boolean hasCollectionByName(String name){
        for (int i = 0; i < getCollections().size(); i++) {
            if (collections.get(i).getName().equals(name))
                return true;
        }
        return false;
    }

    /**
     * Deletes a collection by its URL,
     * throws an IllegalArgumentException if no such collection is found
     *
     * @param name The URL of the collection to be deleted
     */
    public void deleteCollectionByName(String name) {
        for (Collection collection : collections) {
            if (collection.getName().equals(name)){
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
    public void deleteCollection(Collection someCollection){
        for (Collection collection: collections){
            if (collection.getName().equals(someCollection.getName())){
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
        res += "\n " + locale.getLanguage();
        return res;
    }


}
