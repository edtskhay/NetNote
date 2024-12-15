package commons;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Config {
    private ArrayList<Collection> collections;

    public Config() {
        this.collections = new ArrayList<>();
    }

    public List<Collection> getCollections() {
        return collections;
    }

    public void setCollections() {
        this.collections = collections;
    }

    public void addCollection(Collection collection) {
        this.collections.add(collection);
    }

    /**
     * Deletes a collection by its server-side URL,
     * throws an IllegalArgumentException if no such collection is found
     *
     * @param secondaryURL
     */
    public void deleteCollectionByURL(String secondaryURL) {
        for (int i = 0; i < collections.size(); i++) {
            if (collections.get(i).getURL().equals(secondaryURL)) {
                collections.remove(i);
                return;
            }
        }
        throw new IllegalArgumentException("Trying to delete a non-existent collection name");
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
            res += collections.get(i).getURL();
            if(i != collections.size() - 1)
                res += ", ";
        }
        res += " ]";
        return res;
    }
}
