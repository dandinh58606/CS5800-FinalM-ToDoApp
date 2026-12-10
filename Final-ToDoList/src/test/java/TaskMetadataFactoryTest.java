import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TaskMetadataFactoryTest {

    private TaskMetadataFactory factory;

    @BeforeEach
    void setUp() {
        factory = new TaskMetadataFactory();
    }

    @Test
    void returnsSameFlyweightInstanceForRepeatedCategory() {
        TaskMetadataFlyweight first = factory.getMetadata("School");
        TaskMetadataFlyweight second = factory.getMetadata("School");

        assertSame(first, second, "Flyweight factory should return the exact same cached instance.");
        assertEquals(1, factory.getCacheSize());
    }

    @Test
    void normalizesCaseAndWhitespaceWhenCaching() {
        TaskMetadataFlyweight first = factory.getMetadata("Work");
        TaskMetadataFlyweight second = factory.getMetadata("  work  ");

        assertSame(first, second);
        assertEquals(1, factory.getCacheSize());
    }

    @Test
    void cachesSeparateInstancesForDistinctCategories() {
        TaskMetadataFlyweight school = factory.getMetadata("School");
        TaskMetadataFlyweight personal = factory.getMetadata("Personal");
        TaskMetadataFlyweight custom = factory.getMetadata("Fitness");

        assertNotSame(school, personal);
        assertEquals(3, factory.getCacheSize());
        assertEquals("[FITNESS]", custom.getCliBadge());
        assertEquals("#6B7280", custom.getColorHex());
    }

    @Test
    void throwsExceptionWhenCategoryIsNullOrBlank() {
        assertThrows(IllegalArgumentException.class, () -> factory.getMetadata(null));
        assertThrows(IllegalArgumentException.class, () -> factory.getMetadata("   "));
    }
}