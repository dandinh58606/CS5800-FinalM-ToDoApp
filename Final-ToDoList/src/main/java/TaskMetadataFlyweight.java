import java.util.Objects;

public final class TaskMetadataFlyweight {
    private final String category;
    private final String cliBadge;
    private final String colorHex;

    public TaskMetadataFlyweight(String category, String cliBadge, String colorHex) {
        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("Category cannot be null or blank.");
        }
        this.category = category;
        this.cliBadge = (cliBadge == null || cliBadge.isBlank())
                ? "[" + category.toUpperCase() + "]"
                : cliBadge;
        this.colorHex = (colorHex == null || colorHex.isBlank())
                ? "#FFFFFF"
                : colorHex;
    }

    public String getCategory() {
        return category;
    }

    public String getCliBadge() {
        return cliBadge;
    }

    public String getColorHex() {
        return colorHex;
    }

    @Override
    public String toString() {
        return cliBadge + " (" + category + ", " + colorHex + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TaskMetadataFlyweight that)) return false;
        return Objects.equals(category, that.category)
                && Objects.equals(cliBadge, that.cliBadge)
                && Objects.equals(colorHex, that.colorHex);
    }

    @Override
    public int hashCode() {
        return Objects.hash(category, cliBadge, colorHex);
    }
}