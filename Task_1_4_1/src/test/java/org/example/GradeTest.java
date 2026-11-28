package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Тесты для класса Grade.
 */
public class GradeTest {
    @Test
    void createsGradeWithNumericValue() {
        Grade grade = new Grade(
                "Математика", 1, GradeValue.EXCELLENT, ControlType.EXAM);

        assertEquals("Математика", grade.getSubjectName());
        assertEquals(1, grade.getSemester());
        assertEquals(GradeValue.EXCELLENT, grade.getGradeValue());
        assertEquals(ControlType.EXAM, grade.getControlType());
    }

    @Test
    void createsGradeWithPassedValueForCredit() {
        Grade grade = new Grade(
                "История", 1, GradeValue.PASSED, ControlType.CREDIT);

        assertEquals(GradeValue.PASSED, grade.getGradeValue());
    }

    @Test
    void createsGradeWithNotPassedValueForCredit() {
        Grade grade = new Grade(
                "История", 1, GradeValue.NOT_PASSED, ControlType.CREDIT);

        assertEquals(GradeValue.NOT_PASSED, grade.getGradeValue());
    }

    @Test
    void rejectsNullSubjectName() {
        assertThrows(IllegalArgumentException.class,
                () -> new Grade(null, 1, GradeValue.EXCELLENT, ControlType.EXAM));
    }

    @Test
    void rejectsEmptySubjectName() {
        assertThrows(IllegalArgumentException.class,
                () -> new Grade("", 1, GradeValue.EXCELLENT, ControlType.EXAM));
    }

    @Test
    void rejectsBlankSubjectName() {
        assertThrows(IllegalArgumentException.class,
                () -> new Grade("   ", 1, GradeValue.EXCELLENT, ControlType.EXAM));
    }

    @Test
    void rejectsZeroSemester() {
        assertThrows(IllegalArgumentException.class,
                () -> new Grade("Математика", 0, GradeValue.EXCELLENT, ControlType.EXAM));
    }

    @Test
    void rejectsNegativeSemester() {
        assertThrows(IllegalArgumentException.class,
                () -> new Grade("Математика", -1, GradeValue.EXCELLENT, ControlType.EXAM));
    }

    @Test
    void rejectsNullGradeValue() {
        assertThrows(IllegalArgumentException.class,
                () -> new Grade("Математика", 1, null, ControlType.EXAM));
    }

    @Test
    void rejectsNullControlType() {
        assertThrows(IllegalArgumentException.class,
                () -> new Grade("Математика", 1, GradeValue.EXCELLENT, null));
    }

    @Test
    void rejectsNumericGradeForCredit() {
        assertThrows(IllegalArgumentException.class,
                () -> new Grade("История", 1, GradeValue.EXCELLENT, ControlType.CREDIT));
    }

    @Test
    void rejectsPassedValueForExam() {
        assertThrows(IllegalArgumentException.class,
                () -> new Grade("Математика", 1, GradeValue.PASSED, ControlType.EXAM));
    }

    @Test
    void rejectsNotPassedValueForExam() {
        assertThrows(IllegalArgumentException.class,
                () -> new Grade("Математика", 1, GradeValue.NOT_PASSED, ControlType.EXAM));
    }
}
