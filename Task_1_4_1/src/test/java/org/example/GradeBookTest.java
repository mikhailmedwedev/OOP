package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Тесты для класса GradeBook
 */
class GradeBookTest {
    private PlannedAssessment assessment(
            String subjectName, int semester, ControlType controlType) {
        return new PlannedAssessment(subjectName, semester, controlType);
    }

    private Grade grade(
            String subjectName, int semester,
            GradeValue gradeValue, ControlType controlType) {
        return new Grade(subjectName, semester, gradeValue, controlType);
    }

    private Curriculum curriculum(PlannedAssessment... assessments) {
        Curriculum curriculum = new Curriculum();

        for (PlannedAssessment assessment : assessments) {
            curriculum.addAssessment(assessment);
        }

        return curriculum;
    }

    @Test
    void rejectsNullEducationType() {
        assertThrows(IllegalArgumentException.class,
                () -> new GradeBook(null, 1, new Curriculum()));
    }

    @Test
    void rejectsZeroCurrentSemester() {
        assertThrows(IllegalArgumentException.class,
                () -> new GradeBook(EducationType.PAID, 0, new Curriculum()));
    }

    @Test
    void rejectsNegativeCurrentSemester() {
        assertThrows(IllegalArgumentException.class,
                () -> new GradeBook(EducationType.PAID, -1, new Curriculum()));
    }

    @Test
    void rejectsNullCurriculum() {
        assertThrows(IllegalArgumentException.class,
                () -> new GradeBook(EducationType.PAID, 1, null));
    }

    @Test
    void addsGrade() {
        Curriculum curriculum = curriculum(
                assessment("Математика", 1, ControlType.EXAM));

        GradeBook gradeBook = new GradeBook(
                EducationType.PAID, 1, curriculum);

        Grade grade = grade(
                "Математика", 1, GradeValue.EXCELLENT, ControlType.EXAM);

        gradeBook.addGrade(grade);

        assertEquals(1, gradeBook.getGrades().size());
        assertSame(grade, gradeBook.getGrades().get(0));
    }

    @Test
    void rejectsNullGrade() {
        GradeBook gradeBook = new GradeBook(
                EducationType.PAID, 1, new Curriculum());

        assertThrows(IllegalArgumentException.class,
                () -> gradeBook.addGrade(null));
    }

    @Test
    void rejectsGradeFromFutureSemester() {
        Curriculum curriculum = curriculum(
                assessment("Математика", 2, ControlType.EXAM));

        GradeBook gradeBook = new GradeBook(
                EducationType.PAID, 1, curriculum);

        Grade grade = grade(
                "Математика", 2, GradeValue.EXCELLENT, ControlType.EXAM);

        assertThrows(IllegalArgumentException.class,
                () -> gradeBook.addGrade(grade));
    }

    @Test
    void rejectsGradeNotInCurriculum() {
        GradeBook gradeBook = new GradeBook(
                EducationType.PAID, 1, new Curriculum());

        Grade grade = grade(
                "Математика", 1, GradeValue.EXCELLENT, ControlType.EXAM);

        assertThrows(IllegalArgumentException.class,
                () -> gradeBook.addGrade(grade));
    }

    @Test
    void rejectsDuplicateGrade() {
        Curriculum curriculum = curriculum(
                assessment("Математика", 1, ControlType.EXAM));

        GradeBook gradeBook = new GradeBook(
                EducationType.PAID, 1, curriculum);

        gradeBook.addGrade(grade(
                "Математика", 1, GradeValue.EXCELLENT, ControlType.EXAM));

        assertThrows(IllegalArgumentException.class,
                () -> gradeBook.addGrade(
                        grade("Математика", 1, GradeValue.GOOD, ControlType.EXAM)));
    }

    @Test
    void returnsUnmodifiableGradesList() {
        Curriculum curriculum = curriculum(
                assessment("Математика", 1, ControlType.EXAM));

        GradeBook gradeBook = new GradeBook(
                EducationType.PAID, 1, curriculum);

        gradeBook.addGrade(
                grade("Математика", 1, GradeValue.EXCELLENT, ControlType.EXAM));

        assertThrows(UnsupportedOperationException.class,
                () -> gradeBook.getGrades().clear());
    }

    // Проверка среднего балла

    @Test
    void returnsZeroWhenThereAreNoGrades() {
        GradeBook gradeBook = new GradeBook(
                EducationType.PAID, 1, new Curriculum());

        assertEquals(0.0, gradeBook.getAverageGrade(), 0.001);
    }

    @Test
    void calculatesAverageGradeIgnoringCredits() {
        Curriculum curriculum = curriculum(
                assessment("Математика", 1, ControlType.EXAM),
                assessment("Физика", 1, ControlType.EXAM),
                assessment("История", 1, ControlType.CREDIT),
                assessment("Физкультура", 1, ControlType.CREDIT));

        GradeBook gradeBook = new GradeBook(
                EducationType.PAID, 1, curriculum);

        gradeBook.addGrade(
                grade("Математика", 1, GradeValue.EXCELLENT, ControlType.EXAM));

        gradeBook.addGrade(
                grade("Физика", 1, GradeValue.GOOD, ControlType.EXAM));

        gradeBook.addGrade(
                grade("История", 1, GradeValue.PASSED, ControlType.CREDIT));

        gradeBook.addGrade(
                grade("Физкультура", 1, GradeValue.NOT_PASSED, ControlType.CREDIT));

        assertEquals(4.5, gradeBook.getAverageGrade(), 0.001);
    }

    @Test
    void returnsZeroWhenThereAreOnlyCredits() {
        Curriculum curriculum = curriculum(
                assessment("История", 1, ControlType.CREDIT),
                assessment("Физкультура", 1, ControlType.CREDIT));

        GradeBook gradeBook = new GradeBook(
                EducationType.PAID, 1, curriculum);

        gradeBook.addGrade(
                grade("История", 1, GradeValue.PASSED, ControlType.CREDIT));

        gradeBook.addGrade(
                grade("Физкультура", 1, GradeValue.NOT_PASSED, ControlType.CREDIT));

        assertEquals(0.0, gradeBook.getAverageGrade(), 0.001);
    }

    // Проверка перевода на бюджет

    @Test
    void cannotTransferWhenAlreadyStudyingOnBudget() {
        GradeBook gradeBook = new GradeBook(
                EducationType.BUDGET, 3, new Curriculum());

        assertFalse(gradeBook.canTransferToBudget());
    }

    @Test
    void cannotTransferBeforeThirdSemester() {
        GradeBook gradeBook = new GradeBook(
                EducationType.PAID, 2, new Curriculum());

        assertFalse(gradeBook.canTransferToBudget());
    }

    @Test
    void cannotTransferWhenPreviousSemesterHasNoExams() {
        Curriculum curriculum = curriculum(
                assessment("Математика", 1, ControlType.EXAM));

        GradeBook gradeBook = new GradeBook(
                EducationType.PAID, 3, curriculum);

        gradeBook.addGrade(
                grade("Математика", 1, GradeValue.EXCELLENT, ControlType.EXAM));

        assertFalse(gradeBook.canTransferToBudget());
    }

    @Test
    void cannotTransferWhenSecondPreviousSemesterHasNoExams() {
        Curriculum curriculum = curriculum(
                assessment("Математика", 2, ControlType.EXAM));

        GradeBook gradeBook = new GradeBook(
                EducationType.PAID, 3, curriculum);

        gradeBook.addGrade(
                grade("Математика", 2, GradeValue.EXCELLENT, ControlType.EXAM));

        assertFalse(gradeBook.canTransferToBudget());
    }

    @Test
    void cannotTransferWhenPlannedExamHasNoGrade() {
        Curriculum curriculum = curriculum(
                assessment("Математика", 1, ControlType.EXAM),
                assessment("Физика", 2, ControlType.EXAM));

        GradeBook gradeBook = new GradeBook(
                EducationType.PAID, 3, curriculum);

        gradeBook.addGrade(
                grade("Математика", 1, GradeValue.EXCELLENT, ControlType.EXAM));

        assertFalse(gradeBook.canTransferToBudget());
    }

    @Test
    void cannotTransferWithSatisfactoryExamGrade() {
        Curriculum curriculum = curriculum(
                assessment("Математика", 1, ControlType.EXAM),
                assessment("Физика", 2, ControlType.EXAM));

        GradeBook gradeBook = new GradeBook(
                EducationType.PAID, 3, curriculum);

        gradeBook.addGrade(
                grade("Математика", 1, GradeValue.SATISFACTORY, ControlType.EXAM));

        gradeBook.addGrade(
                grade("Физика", 2, GradeValue.EXCELLENT, ControlType.EXAM));

        assertFalse(gradeBook.canTransferToBudget());
    }

    @Test
    void cannotTransferWithUnsatisfactoryExamGrade() {
        Curriculum curriculum = curriculum(
                assessment("Математика", 1, ControlType.EXAM),
                assessment("Физика", 2, ControlType.EXAM));

        GradeBook gradeBook = new GradeBook(
                EducationType.PAID, 3, curriculum);

        gradeBook.addGrade(
                grade("Математика", 1, GradeValue.UNSATISFACTORY, ControlType.EXAM));

        gradeBook.addGrade(
                grade("Физика", 2, GradeValue.EXCELLENT, ControlType.EXAM));

        assertFalse(gradeBook.canTransferToBudget());
    }

    @Test
    void canTransferWhenAllExamGradesAreGoodOrExcellent() {
        Curriculum curriculum = curriculum(
                assessment("Математика", 1, ControlType.EXAM),
                assessment("Физика", 2, ControlType.EXAM));

        GradeBook gradeBook = new GradeBook(
                EducationType.PAID, 3, curriculum);

        gradeBook.addGrade(
                grade("Математика", 1, GradeValue.GOOD, ControlType.EXAM));

        gradeBook.addGrade(
                grade("Физика", 2, GradeValue.EXCELLENT, ControlType.EXAM));

        assertTrue(gradeBook.canTransferToBudget());
    }

    @Test
    void checksEveryPlannedExamForBudgetTransfer() {
        Curriculum curriculum = curriculum(
                assessment("Математика", 1, ControlType.EXAM),
                assessment("Физика", 1, ControlType.EXAM),
                assessment("История", 2, ControlType.EXAM));

        GradeBook gradeBook = new GradeBook(
                EducationType.PAID, 3, curriculum);

        gradeBook.addGrade(
                grade("Математика", 1, GradeValue.EXCELLENT, ControlType.EXAM));

        gradeBook.addGrade(
                grade("Физика", 1, GradeValue.GOOD, ControlType.EXAM));

        assertFalse(gradeBook.canTransferToBudget());
    }

    @Test
    void canGetRedDiplomaWithExactly75PercentExcellentGrades() {
        Curriculum curriculum = curriculum(
                assessment("Математика", 1, ControlType.EXAM),
                assessment("Физика", 1, ControlType.EXAM),
                assessment("История", 1, ControlType.EXAM),
                assessment("Программирование", 1, ControlType.EXAM),
                assessment("ВКР", 8, ControlType.THESIS));

        GradeBook gradeBook = new GradeBook(
                EducationType.PAID, 2, curriculum);

        gradeBook.addGrade(
                grade("Математика", 1, GradeValue.EXCELLENT, ControlType.EXAM));

        gradeBook.addGrade(
                grade("Физика", 1, GradeValue.EXCELLENT, ControlType.EXAM));

        gradeBook.addGrade(
                grade("История", 1, GradeValue.EXCELLENT, ControlType.EXAM));

        gradeBook.addGrade(
                grade("Программирование", 1, GradeValue.GOOD, ControlType.EXAM));

        assertTrue(gradeBook.canGetRedDiploma());
    }

    @Test
    void cannotGetRedDiplomaWithLessThan75PercentExcellentGrades() {
        Curriculum curriculum = curriculum(
                assessment("Математика", 1, ControlType.EXAM),
                assessment("Физика", 1, ControlType.EXAM),
                assessment("История", 1, ControlType.EXAM),
                assessment("Программирование", 1, ControlType.EXAM),
                assessment("ВКР", 8, ControlType.THESIS));

        GradeBook gradeBook = new GradeBook(
                EducationType.PAID, 2, curriculum);

        gradeBook.addGrade(
                grade("Математика", 1, GradeValue.EXCELLENT, ControlType.EXAM));

        gradeBook.addGrade(
                grade("Физика", 1, GradeValue.EXCELLENT, ControlType.EXAM));

        gradeBook.addGrade(
                grade("История", 1, GradeValue.GOOD, ControlType.EXAM));

        gradeBook.addGrade(
                grade("Программирование", 1, GradeValue.GOOD, ControlType.EXAM));

        assertFalse(gradeBook.canGetRedDiploma());
    }

    @Test
    void cannotGetRedDiplomaWithSatisfactoryGrade() {
        Curriculum curriculum = curriculum(
                assessment("Математика", 1, ControlType.EXAM),
                assessment("Физика", 1, ControlType.EXAM),
                assessment("ВКР", 8, ControlType.THESIS));

        GradeBook gradeBook = new GradeBook(
                EducationType.PAID, 2, curriculum);

        gradeBook.addGrade(
                grade("Математика", 1, GradeValue.EXCELLENT, ControlType.EXAM));

        gradeBook.addGrade(
                grade("Физика", 1, GradeValue.SATISFACTORY, ControlType.EXAM));

        assertFalse(gradeBook.canGetRedDiploma());
    }

    @Test
    void cannotGetRedDiplomaWithUnsatisfactoryGrade() {
        Curriculum curriculum = curriculum(
                assessment("Математика", 1, ControlType.EXAM),
                assessment("Физика", 1, ControlType.EXAM),
                assessment("ВКР", 8, ControlType.THESIS));

        GradeBook gradeBook = new GradeBook(
                EducationType.PAID, 2, curriculum);

        gradeBook.addGrade(
                grade("Математика", 1, GradeValue.EXCELLENT, ControlType.EXAM));

        gradeBook.addGrade(
                grade("Физика", 1, GradeValue.UNSATISFACTORY, ControlType.EXAM));

        assertFalse(gradeBook.canGetRedDiploma());
    }

    @Test
    void cannotGetRedDiplomaWhenPastAssessmentHasNoGrade() {
        Curriculum curriculum = curriculum(
                assessment("Математика", 1, ControlType.EXAM),
                assessment("Физика", 1, ControlType.EXAM),
                assessment("ВКР", 8, ControlType.THESIS));

        GradeBook gradeBook = new GradeBook(
                EducationType.PAID, 2, curriculum);

        gradeBook.addGrade(
                grade("Математика", 1, GradeValue.EXCELLENT, ControlType.EXAM));

        assertFalse(gradeBook.canGetRedDiploma());
    }

    @Test
    void canGetRedDiplomaWhenFutureAssessmentCanStillBeExcellent() {
        Curriculum curriculum = curriculum(
                assessment("Математика", 1, ControlType.EXAM),
                assessment("Физика", 1, ControlType.EXAM),
                assessment("История", 1, ControlType.EXAM),
                assessment("Программирование", 3, ControlType.EXAM),
                assessment("ВКР", 8, ControlType.THESIS));

        GradeBook gradeBook = new GradeBook(
                EducationType.PAID, 2, curriculum);

        gradeBook.addGrade(
                grade("Математика", 1, GradeValue.EXCELLENT, ControlType.EXAM));

        gradeBook.addGrade(
                grade("Физика", 1, GradeValue.EXCELLENT, ControlType.EXAM));

        gradeBook.addGrade(
                grade("История", 1, GradeValue.EXCELLENT, ControlType.EXAM));

        assertTrue(gradeBook.canGetRedDiploma());
    }

    @Test
    void cannotGetRedDiplomaWithoutDiplomaAssessments() {
        Curriculum curriculum = curriculum(
                assessment("ВКР", 8, ControlType.THESIS));

        GradeBook gradeBook = new GradeBook(
                EducationType.PAID, 2, curriculum);

        assertFalse(gradeBook.canGetRedDiploma());
    }

    @Test
    void cannotGetRedDiplomaWithoutThesis() {
        Curriculum curriculum = curriculum(
                assessment("Математика", 1, ControlType.EXAM));

        GradeBook gradeBook = new GradeBook(
                EducationType.PAID, 2, curriculum);

        gradeBook.addGrade(
                grade("Математика", 1, GradeValue.EXCELLENT, ControlType.EXAM));

        assertFalse(gradeBook.canGetRedDiploma());
    }

    @Test
    void cannotGetRedDiplomaWhenThesisGradeIsNotExcellent() {
        Curriculum curriculum = curriculum(
                assessment("Математика", 1, ControlType.EXAM),
                assessment("ВКР", 1, ControlType.THESIS));

        GradeBook gradeBook = new GradeBook(
                EducationType.PAID, 2, curriculum);

        gradeBook.addGrade(
                grade("Математика", 1, GradeValue.EXCELLENT, ControlType.EXAM));

        gradeBook.addGrade(
                grade("ВКР", 1, GradeValue.GOOD, ControlType.THESIS));

        assertFalse(gradeBook.canGetRedDiploma());
    }

    @Test
    void cannotGetRedDiplomaWhenPastThesisHasNoGrade() {
        Curriculum curriculum = curriculum(
                assessment("Математика", 1, ControlType.EXAM),
                assessment("ВКР", 1, ControlType.THESIS));

        GradeBook gradeBook = new GradeBook(
                EducationType.PAID, 2, curriculum);

        gradeBook.addGrade(
                grade("Математика", 1, GradeValue.EXCELLENT, ControlType.EXAM));

        assertFalse(gradeBook.canGetRedDiploma());
    }

    @Test
    void canGetRedDiplomaWhenThesisGradeIsExcellent() {
        Curriculum curriculum = curriculum(
                assessment("Математика", 1, ControlType.EXAM),
                assessment("ВКР", 1, ControlType.THESIS));

        GradeBook gradeBook = new GradeBook(
                EducationType.PAID, 2, curriculum);

        gradeBook.addGrade(
                grade("Математика", 1, GradeValue.EXCELLENT, ControlType.EXAM));

        gradeBook.addGrade(
                grade("ВКР", 1, GradeValue.EXCELLENT, ControlType.THESIS));

        assertTrue(gradeBook.canGetRedDiploma());
    }

    @Test
    void considersOnlyLastDiplomaAssessmentForSubject() {
        Curriculum curriculum = curriculum(
                assessment("Математика", 1, ControlType.EXAM),
                assessment("Математика", 2, ControlType.EXAM),
                assessment("Физика", 2, ControlType.EXAM),
                assessment("ВКР", 8, ControlType.THESIS));

        GradeBook gradeBook = new GradeBook(
                EducationType.PAID, 3, curriculum);

        gradeBook.addGrade(
                grade("Математика", 1, GradeValue.SATISFACTORY, ControlType.EXAM));

        gradeBook.addGrade(
                grade("Математика", 2, GradeValue.EXCELLENT, ControlType.EXAM));

        gradeBook.addGrade(
                grade("Физика", 2, GradeValue.EXCELLENT, ControlType.EXAM));

        assertTrue(gradeBook.canGetRedDiploma());
    }

    @Test
    void ignoresTaskTestColloquiumAndCreditForRedDiploma() {
        Curriculum curriculum = curriculum(
                assessment("Математика", 1, ControlType.EXAM),
                assessment("Задание", 1, ControlType.TASK),
                assessment("Контрольная", 1, ControlType.TEST),
                assessment("Коллоквиум", 1, ControlType.COLLOQUIUM),
                assessment("История", 1, ControlType.CREDIT),
                assessment("ВКР", 8, ControlType.THESIS));

        GradeBook gradeBook = new GradeBook(
                EducationType.PAID, 2, curriculum);

        gradeBook.addGrade(
                grade("Математика", 1, GradeValue.EXCELLENT, ControlType.EXAM));

        gradeBook.addGrade(
                grade("Задание", 1, GradeValue.UNSATISFACTORY, ControlType.TASK));

        gradeBook.addGrade(
                grade("Контрольная", 1, GradeValue.UNSATISFACTORY, ControlType.TEST));

        gradeBook.addGrade(
                grade("Коллоквиум", 1, GradeValue.UNSATISFACTORY, ControlType.COLLOQUIUM));

        gradeBook.addGrade(
                grade("История", 1, GradeValue.NOT_PASSED, ControlType.CREDIT));

        assertTrue(gradeBook.canGetRedDiploma());
    }

    @Test
    void includesDifferentiatedCreditAndPracticeInRedDiploma() {
        ControlType[] controlTypes = {
                ControlType.DIFFERENTIATED_CREDIT,
                ControlType.PRACTICE
        };

        for (ControlType controlType : controlTypes) {
            Curriculum curriculum = curriculum(
                    assessment("Математика", 1, ControlType.EXAM),
                    assessment("Дополнительная аттестация", 1, controlType),
                    assessment("ВКР", 8, ControlType.THESIS));

            GradeBook gradeBook = new GradeBook(
                    EducationType.PAID, 2, curriculum);

            gradeBook.addGrade(
                    grade("Математика", 1, GradeValue.EXCELLENT, ControlType.EXAM));

            gradeBook.addGrade(
                    grade("Дополнительная аттестация", 1,
                            GradeValue.SATISFACTORY, controlType));

            assertFalse(gradeBook.canGetRedDiploma());
        }
    }
}
