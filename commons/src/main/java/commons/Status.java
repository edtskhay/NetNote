package commons;

public enum Status {
    EXISTS("Collection already exists"),
    NOT_FOUND("Collection will be updated"),
    DUPLICATE("There is already a collection with this identifier"),
    TO_CREATE("The collection will be created"),
    ERROR("An internal error has occurred");

    private final String explanation;

    Status(String explanation) {
        this.explanation = explanation;
    }

    public String getExplanation() {
        return this.explanation;
    }
}
