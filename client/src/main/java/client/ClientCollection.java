package client;

public record ClientCollection(String name, String primaryURL, String secondaryURL, boolean defaultCollection) {

    /**
     * Gets the complete URL for the collection as entered by the user
     * @return The URL
     */
    public String getURL() {
        return primaryURL() + secondaryURL();
    }

    /**
     * Since you can't set any values, use this to change the defaultCollection variable
     * @param isDefault The new value for the default flag
     * @return Copy of the current collection with the new default flag
     */
    public ClientCollection partialCopy(boolean isDefault) {
        return new ClientCollection(name, primaryURL, secondaryURL, isDefault);
    }
}
