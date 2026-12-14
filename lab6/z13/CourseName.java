public class CourseName {
    private final String displayValue;
    private final String searchKey;

    public CourseName(String displayValue, NameNormalizer normalizer) {
        this.displayValue = displayValue;
        this.searchKey = normalizer.normalize(displayValue);
    }

    public String getDisplayValue() {
        return displayValue;
    }

    public String getSearchKey() {
        return searchKey;
    }
}
