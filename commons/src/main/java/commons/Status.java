package commons;

public enum Status {
    EXISTS("The collection exists"),
    NOT_FOUND("There is no collection with such identifier"),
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
