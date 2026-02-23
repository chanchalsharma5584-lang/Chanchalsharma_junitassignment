package org.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class studentgradecalculatorTest {
    @Test
    void averageCalculatedCorrectlyForMultipleMarks() {
        studentgradecalculator calc = new studentgradecalculator();
        calc.addMarks(50);
        calc.addMarks(60);
        calc.addMarks(70);

        assertEquals(60.0, calc.calculateAverage());
    }

    @Test
    void returnsPassWhenAverageIs40OrMore() {
        studentgradecalculator calc = new studentgradecalculator ();
        calc.addMarks(40);
        calc.addMarks(50);

        assertEquals("PASS", calc.getResult());
    }

    @Test
    void returnsFailWhenAverageBelow40() {
        studentgradecalculator  calc = new studentgradecalculator ();
        calc.addMarks(20);
        calc.addMarks(30);

        assertEquals("FAIL", calc.getResult());
    }

    @Test
    void addingNegativeMarksThrowsException() {
        studentgradecalculator  calc = new studentgradecalculator();

        assertThrows(IllegalArgumentException.class, () -> {
            calc.addMarks(-10);
        });
    }

    @Test
    void noMarksAddedThrowsException() {
        studentgradecalculator calc = new studentgradecalculator();

        assertThrows(IllegalStateException.class, calc::calculateAverage);
    }

}