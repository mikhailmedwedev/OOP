package org.example;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Тесты для класса Curriculum.
 */
public class CurriculumTest {
    @Test
    void createsEmptyCurriculum() {
        Curriculum curriculum = new Curriculum();

        assertTrue(curriculum.getAssessments().isEmpty());
    }

    @Test
    void addsAssessment() {
        Curriculum curriculum = new Curriculum();
        PlannedAssessment assessment = new PlannedAssessment(
                "Математика", 1, ControlType.EXAM);

        curriculum.addAssessment(assessment);

        assertEquals(1, curriculum.getAssessments().size());
        assertEquals(assessment, curriculum.getAssessments().get(0));
    }

    @Test
    void rejectsNullAssessment() {
        Curriculum curriculum = new Curriculum();

        assertThrows(IllegalArgumentException.class,
                () -> curriculum.addAssessment(null));
    }

    @Test
    void rejectsDuplicateAssessment() {
        Curriculum curriculum = new Curriculum();

        PlannedAssessment assessment = new PlannedAssessment(
                "Математика", 1, ControlType.EXAM);

        curriculum.addAssessment(assessment);

        assertThrows(IllegalArgumentException.class,
                () -> curriculum.addAssessment(
                        new PlannedAssessment("Математика", 1, ControlType.EXAM)));
    }

    @Test
    void allowsSameSubjectInDifferentSemesters() {
        Curriculum curriculum = new Curriculum();

        curriculum.addAssessment(new PlannedAssessment(
                "Математика", 1, ControlType.EXAM));

        curriculum.addAssessment(new PlannedAssessment(
                "Математика", 2, ControlType.EXAM));

        assertEquals(2, curriculum.getAssessments().size());
    }

    @Test
    void allowsDifferentControlTypesForSameSubject() {
        Curriculum curriculum = new Curriculum();

        curriculum.addAssessment(new PlannedAssessment(
                "Математика", 1, ControlType.EXAM));

        curriculum.addAssessment(new PlannedAssessment(
                "Математика", 1, ControlType.DIFFERENTIATED_CREDIT));

        assertEquals(2, curriculum.getAssessments().size());
    }

    @Test
    void rejectsSecondThesis() {
        Curriculum curriculum = new Curriculum();

        curriculum.addAssessment(new PlannedAssessment(
                "ВКР", 8, ControlType.THESIS));

        assertThrows(IllegalArgumentException.class,
                () -> curriculum.addAssessment(
                        new PlannedAssessment("Другая ВКР", 8, ControlType.THESIS)));
    }

    @Test
    void returnsUnmodifiableAssessmentList() {
        Curriculum curriculum = new Curriculum();

        curriculum.addAssessment(new PlannedAssessment(
                "Математика", 1, ControlType.EXAM));

        List<PlannedAssessment> assessments = curriculum.getAssessments();

        assertThrows(UnsupportedOperationException.class,
                () -> assessments.add(
                        new PlannedAssessment("Физика", 1, ControlType.EXAM)));
    }

    @Test
    void returnsSnapshotOfAssessments() {
        Curriculum curriculum = new Curriculum();

        curriculum.addAssessment(new PlannedAssessment(
                "Математика", 1, ControlType.EXAM));

        List<PlannedAssessment> assessments = curriculum.getAssessments();

        curriculum.addAssessment(new PlannedAssessment(
                "Физика", 1, ControlType.EXAM));

        assertEquals(1, assessments.size());
        assertEquals(2, curriculum.getAssessments().size());
    }
}
