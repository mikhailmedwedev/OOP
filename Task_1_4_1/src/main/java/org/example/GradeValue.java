package org.example;

/**
 * Перечисление возможных значений оценки.
 */
public enum GradeValue {
    EXCELLENT(5),
    GOOD(4),
    SATISFACTORY(3),
    UNSATISFACTORY(2),
    PASSED(null),
    NOT_PASSED(null);

    private final Integer numericValue;

    /**
     * Создаёт значение оценки с соответствующим числовым баллом.
     *
     * @param numericValue числовое значение оценки или null для зачёта
     */
    GradeValue(Integer numericValue) {
        this.numericValue = numericValue;
    }

    /**
     * Возвращает числовое значение оценки.
     *
     * @return числовой балл или null, если оценка не является числовой
     */
    public Integer getNumericValue() {
        return numericValue;
    }
}
