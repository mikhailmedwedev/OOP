package org.example;

import java.util.ArrayList;
import java.util.List;

/**
 * Зачётная книжка студента с оценками и учебным планом.
 */
public class GradeBook {
    private final List<Grade> grades;
    private final EducationType educationType;
    private final int currentSemester;
    private final Curriculum curriculum;

    /**
     * Создаёт зачётную книжку для указанной формы обучения и семестра.
     *
     * @param educationType форма обучения
     * @param currentSemester текущий семестр
     * @param curriculum учебный план студента
     */
    public GradeBook(EducationType educationType, int currentSemester, Curriculum curriculum) {
        if (educationType == null) {
            throw new IllegalArgumentException("Форма обучения не может быть null");
        }
        if (currentSemester <= 0) {
            throw new IllegalArgumentException("Номер семестра должен быть положителен");
        }
        if (curriculum == null) {
            throw new IllegalArgumentException("Учебный план не может быть null");
        }

        this.educationType = educationType;
        this.currentSemester = currentSemester;
        this.curriculum = curriculum;
        this.grades = new ArrayList<>();
    }

    /**
     * Добавляет оценку после проверки её соответствия учебному плану.
     *
     * @param grade добавляемая оценка
     */
    public void addGrade(Grade grade) {
        if (grade == null) {
            throw new IllegalArgumentException("Оценка не может быть null");
        }

        if (grade.getSemester() > currentSemester) {
            throw new IllegalArgumentException("Семестр оценки больше текущего семестра");
        }

        if (!isAssessmentPlanned(grade)) {
            throw new IllegalArgumentException("Аттестация отсутствует в учебном плане");
        }

        if (hasGradeForAssessment(grade)) {
            throw new IllegalArgumentException("Оценка за эту аттестацию уже добавлена");
        }

        grades.add(grade);
    }

    /**
     * Вычисляет средний балл по всем числовым оценкам.
     *
     * @return средний балл или 0.0, если числовых оценок нет
     */
    public double getAverageGrade() {
        double gradesSum = 0.0;
        int gradesCount = 0;

        for (Grade grade : grades) {
            if (grade.getGradeValue().getNumericValue() != null) {
                gradesSum += grade.getGradeValue().getNumericValue();
                gradesCount++;
            }
        }

        if (gradesCount == 0) {
            return 0.0;
        }

        return gradesSum / gradesCount;
    }

    /**
     * Возвращает все добавленные оценки.
     *
     * @return неизменяемый список оценок
     */
    public List<Grade> getGrades() {
        return List.copyOf(grades);
    }

    /**
     * Проверяет возможность перевода студента с платного обучения на бюджет.
     *
     * @return true, если выполнены условия перевода, иначе false
     */
    public boolean canTransferToBudget() {
        if (educationType == EducationType.BUDGET || currentSemester < 3) {
            return false;
        }

        boolean hasExamsInPreviousSemester = false;
        boolean hasExamsInSecondPreviousSemester = false;

        for (PlannedAssessment assessment : curriculum.getAssessments()) {
            if (assessment.getControlType() != ControlType.EXAM) {
                continue;
            }

            if (assessment.getSemester() == currentSemester - 1) {
                hasExamsInPreviousSemester = true;
            } else if (assessment.getSemester() == currentSemester - 2) {
                hasExamsInSecondPreviousSemester = true;
            } else {
                continue;
            }

            Grade grade = findGrade(assessment);

            if (grade == null) {
                return false;
            }

            if (grade.getGradeValue() == GradeValue.SATISFACTORY
                    || grade.getGradeValue() == GradeValue.UNSATISFACTORY) {
                return false;
            }
        }

        return hasExamsInPreviousSemester && hasExamsInSecondPreviousSemester;
    }

    /**
     * Проверяет, есть ли соответствующая оценке аттестация в учебном плане.
     *
     * @param grade проверяемая оценка
     * @return true, если аттестация найдена, иначе false
     */
    private boolean isAssessmentPlanned(Grade grade) {
        for (PlannedAssessment assessment : curriculum.getAssessments()) {
            if (assessment.getSubjectName().equals(grade.getSubjectName())
                    && assessment.getSemester() == grade.getSemester()
                    && assessment.getControlType() == grade.getControlType()) {
                return true;
            }
        }

        return false;
    }

    /**
     * Проверяет, добавлялась ли уже оценка за эту аттестацию.
     *
     * @param grade проверяемая оценка
     * @return true, если такая оценка уже есть, иначе false
     */
    private boolean hasGradeForAssessment(Grade grade) {
        for (Grade existing : grades) {
            if (existing.getSubjectName().equals(grade.getSubjectName())
                    && existing.getSemester() == grade.getSemester()
                    && existing.getControlType() == grade.getControlType()) {
                return true;
            }
        }

        return false;
    }

    /**
     * Находит оценку за указанную аттестацию.
     *
     * @param assessment искомая аттестация
     * @return найденная оценка или null, если оценка ещё не добавлена
     */
    private Grade findGrade(PlannedAssessment assessment) {
        for (Grade grade : grades) {
            if (grade.getSubjectName().equals(assessment.getSubjectName())
                    && grade.getSemester() == assessment.getSemester()
                    && grade.getControlType() == assessment.getControlType()) {
                return grade;
            }
        }

        return null;
    }

    /**
     * Проверяет, учитывается ли аттестация при расчёте красного диплома.
     *
     * @param assessment проверяемая аттестация
     * @return true для экзамена, дифференцированного зачёта или практики
     */
    private boolean isDiplomaAssessment(PlannedAssessment assessment) {
        ControlType assessmentControlType = assessment.getControlType();

        return assessmentControlType == ControlType.EXAM
                || assessmentControlType == ControlType.DIFFERENTIATED_CREDIT
                || assessmentControlType == ControlType.PRACTICE;
    }

    /**
     * Проверяет, является ли аттестация последней по предмету для расчёта диплома.
     *
     * @param assessment проверяемая аттестация
     * @return true, если более поздней учитываемой аттестации по предмету нет
     */
    private boolean isLastDiplomaAssessment(PlannedAssessment assessment) {
        for (PlannedAssessment other : curriculum.getAssessments()) {
            if (other.getSubjectName().equals(assessment.getSubjectName())
                    && other.getSemester() > assessment.getSemester()
                    && isDiplomaAssessment(other)) {
                return false;
            }
        }

        return true;
    }

    /**
     * Проверяет, может ли студент получить за ВКР оценку «отлично».
     *
     * @return true, если ВКР ещё предстоит или за неё уже получена оценка «отлично»
     */
    private boolean canGetExcellentThesis() {
        for (PlannedAssessment assessment : curriculum.getAssessments()) {
            if (assessment.getControlType() == ControlType.THESIS) {
                Grade thesisGrade = findGrade(assessment);

                if (thesisGrade == null) {
                    return assessment.getSemester() >= currentSemester;
                }

                return thesisGrade.getGradeValue() == GradeValue.EXCELLENT;
            }
        }

        return false;
    }

    /**
     * Проверяет, может ли студент получить диплом с отличием с учётом текущих оценок.
     *
     * @return true, если выполнены условия получения красного диплома, иначе false
     */
    public boolean canGetRedDiploma() {
        int totalGrades = 0;
        int excellentGrades = 0;
        int remainingGrades = 0;

        for (PlannedAssessment assessment : curriculum.getAssessments()) {
            if (!isDiplomaAssessment(assessment) || !isLastDiplomaAssessment(assessment)) {
                continue;
            }

            totalGrades++;

            Grade grade = findGrade(assessment);

            if (grade == null) {
                if (assessment.getSemester() < currentSemester) {
                    return false;
                }

                remainingGrades++;
            } else {
                if (grade.getGradeValue() == GradeValue.EXCELLENT) {
                    excellentGrades++;
                } else if (grade.getGradeValue() != GradeValue.GOOD) {
                    return false;
                }
            }
        }

        return totalGrades > 0
                && (excellentGrades + remainingGrades) * 100 >= totalGrades * 75
                && canGetExcellentThesis();
    }
}
