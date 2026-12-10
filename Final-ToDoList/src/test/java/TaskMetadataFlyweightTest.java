import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TaskMetadataFlyweightTest {

    @Test
    void constructorStoresProvidedIntrinsicFields() {
        TaskMetadataFlyweight metadata = new TaskMetadataFlyweight("School", "[SCHOOL]", "#3B82F6");

        assertEquals("School", metadata.getCategory());
        assertEquals("[SCHOOL]", metadata.getCliBadge());
        assertEquals("#3B82F6", metadata.getColorHex());
    }

    @Test
    void constructorAppliesDefaultBadgeAndColorWhenBlank() {
        TaskMetadataFlyweight metadata = new TaskMetadataFlyweight("Work", "", null);

        assertEquals("Work", metadata.getCategory());
        assertEquals("[WORK]", metadata.getCliBadge());
        assertEquals("#FFFFFF", metadata.getColorHex());
    }

    @Test
    void constructorThrowsWhenCategoryIsNullOrBlank() {
        assertThrows(IllegalArgumentException.class,
                () -> new TaskMetadataFlyweight(null, "[TAG]", "#000000"));
        assertThrows(IllegalArgumentException.class,
                () -> new TaskMetadataFlyweight("   ", "[TAG]", "#000000"));
    }

    @Test
    void equalsAndHashCodeCompareByValues() {
        TaskMetadataFlyweight first = new TaskMetadataFlyweight("Personal", "[PERSONAL]", "#10B981");
        TaskMetadataFlyweight second = new TaskMetadataFlyweight("Personal", "[PERSONAL]", "#10B981");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }
}