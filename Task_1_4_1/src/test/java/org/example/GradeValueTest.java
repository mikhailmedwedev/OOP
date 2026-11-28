package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Тесты для класса GradeValue.
 */
public class GradeValueTest {
    @Test
    void returnsCorrectNumericValues() {
        assertEquals(5, GradeValue.EXCELLENT.getNumericValue());
        assertEquals(4, GradeValue.GOOD.getNumericValue());
        assertEquals(3, GradeValue.SATISFACTORY.getNumericValue());
        assertEquals(2, GradeValue.UNSATISFACTORY.getNumericValue());
    }

    @Test
    void returnsNullForPassedValue() {
        assertNull(GradeValue.PASSED.getNumericValue());
    }

    @Test
    void returnsNullForNotPassedValue() {
        assertNull(GradeValue.NOT_PASSED.getNumericValue());
    }
}
