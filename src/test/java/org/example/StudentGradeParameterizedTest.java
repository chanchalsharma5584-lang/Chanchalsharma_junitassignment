package org.example;
import org.junit.jupiter.api.Test;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;

import java.util.stream.Stream;

import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.*;

class StudentGradeParameterizedTest {
    // 1️⃣ Valid positive marks should NOT throw exception
    @ParameterizedTest
    @ValueSource(ints = {10, 25, 40, 60, 100})
    void validMarksDoNotThrowException(int mark) {
        studentgradecalculator calc = new   studentgradecalculator();
        assertDoesNotThrow(() -> calc.addMarks(mark));
    }

    // 2️⃣ Test multiple sets of marks and expected averages
    @ParameterizedTest
    @CsvSource({
            "50,60,70,60.0",
            "40,40,40,40.0",
            "20,30,40,30.0"
    })
    void averageCalculatedCorrectly(int m1, int m2, int m3, double expectedAverage) {
        studentgradecalculator calc = new  studentgradecalculator();
        calc.addMarks(m1);
        calc.addMarks(m2);
        calc.addMarks(m3);

        assertEquals(expectedAverage, calc.calculateAverage(), 0.001);
    }

    // 3️⃣ PASS / FAIL results for different mark sets
    @ParameterizedTest
    @CsvSource({
            "50,60,70,PASS",
            "40,40,40,PASS",
            "10,20,30,FAIL"
    })
    void passFailResultCorrect(int m1, int m2, int m3, String expectedResult) {
        studentgradecalculator calc = new  studentgradecalculator();
        calc.addMarks(m1);
        calc.addMarks(m2);
        calc.addMarks(m3);

        assertEquals(expectedResult, calc.getResult());
    }

    // 4️⃣ Negative marks should throw exception
    @ParameterizedTest
    @ValueSource(ints = {-1, -10, -50})
    void negativeMarksThrowException(int mark) {
        studentgradecalculator calc = new  studentgradecalculator();
        assertThrows(IllegalArgumentException.class, () -> calc.addMarks(mark));
    }

    // 5️⃣ Complex test data using MethodSource
    @ParameterizedTest
    @MethodSource("markProvider")
    void averageWithMultipleMarks(int[] marks, double expectedAverage) {
        studentgradecalculator calc = new  studentgradecalculator();
        for (int m : marks) {
            calc.addMarks(m);
        }
        assertEquals(expectedAverage, calc.calculateAverage(), 0.001);
    }

    static Stream<Arguments> markProvider() {
        return Stream.of(
                Arguments.of(new int[]{50, 60}, 55.0),
                Arguments.of(new int[]{40, 50, 60}, 50.0),
                Arguments.of(new int[]{10, 20, 30, 40}, 25.0)
        );
    }

    // Exception case when no marks exist
    @Test
    void noMarksThrowsException() {
        studentgradecalculator calc = new  studentgradecalculator();
        assertThrows(IllegalStateException.class, calc::calculateAverage);
    }
}