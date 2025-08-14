import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StudentTests {

    @Test
    void calculatesAverageCorrectly() {
        Student s = new Student("Test", new int[]{80, 70, 90});
        assertEquals(80, s.calculateAverage(), 0.001);
    }

    @Test
    void detectsPassCorrectly() {
        Student s1 = new Student("Pass", new int[]{60, 70, 80});
        Student s2 = new Student("Fail", new int[]{40, 45, 50});

        assertTrue(s1.hasPassed());
        assertFalse(s2.hasPassed());
    }

    @Test
    void rejectsInvalidGrades() {
        assertThrows(IllegalArgumentException.class, () -> new Student("Bad", new int[]{-5, 50}));
        assertThrows(IllegalArgumentException.class, () -> new Student("Bad", new int[]{101, 50}));
    }

    @Test
    void nameCannotBeBlank() {
        assertThrows(IllegalArgumentException.class, () -> new Student("", new int[]{50, 60}));
    }
}

