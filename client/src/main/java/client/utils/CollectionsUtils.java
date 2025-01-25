package client.utils;

import commons.Collection;

public class CollectionsUtils {

    /**
     * Checks if a collection's name is of form `untitled-<positive non-zero integer>'
     *
     * @param collection collection
     * @return true if matches regex, false otherwise
     */
    public boolean nameIsUntitled(Collection collection) {
        return collection.getName().matches("untitled-[1-9]+[0-9]*");
    }

    /**
     * Returns the integer from an untitled collection name.
     *
     * @param collection collection
     * @return integer from untitled collection name
     */
    public int getUntitledNum(Collection collection) {
        return Integer.parseInt(collection.getName().split("-")[1]);
    }
}
