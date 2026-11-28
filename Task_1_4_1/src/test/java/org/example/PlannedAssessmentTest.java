package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * Тесты для класса PlannedAssessment.
 */
public class PlannedAssessmentTest {
    @Test
    void createsPlannedAssessment() {
        PlannedAssessment assessment = new PlannedAssessment(
                "Математика", 1, ControlType.EXAM);

        assertEquals("Математика", assessment.getSubjectName());
        assertEquals(1, assessment.getSemester());
        assertEquals(ControlType.EXAM, assessment.getControlType());
    }

    @Test
    void rejectsNullSubjectName() {
        assertThrows(IllegalArgumentException.class,
                () -> new PlannedAssessment(null, 1, ControlType.EXAM));
    }

    @Test
    void rejectsEmptySubjectName() {
        assertThrows(IllegalArgumentException.class,
                () -> new PlannedAssessment("", 1, ControlType.EXAM));
    }

    @Test
    void rejectsBlankSubjectName() {
        assertThrows(IllegalArgumentException.class,
                () -> new PlannedAssessment("   ", 1, ControlType.EXAM));
    }

    @Test
    void rejectsZeroSemester() {
        assertThrows(IllegalArgumentException.class,
                () -> new PlannedAssessment("Математика", 0, ControlType.EXAM));
    }

    @Test
    void rejectsNegativeSemester() {
        assertThrows(IllegalArgumentException.class,
                () -> new PlannedAssessment("Математика", -1, ControlType.EXAM));
    }

    @Test
    void rejectsNullControlType() {
        assertThrows(IllegalArgumentException.class,
                () -> new PlannedAssessment("Математика", 1, null));
    }
}
