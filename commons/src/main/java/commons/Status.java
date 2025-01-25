package commons;

public enum Status {
    EXISTS("Collection already exists"),
    NOT_FOUND("Collection will be updated"),
    DUPLICATE("Duplicate exists"),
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
