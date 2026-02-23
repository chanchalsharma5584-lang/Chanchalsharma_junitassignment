package org.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MultiStudentGradeManagerTest {
    @Test
    void multipleStudentsManagedIndependently() {
        MultiStudentGradeManager manager = new MultiStudentGradeManager();

        manager.addStudent("Avi");
        manager.addStudent("Rahul");

        manager.addMarks("Avi", 80);
        manager.addMarks("Rahul", 40);

        assertEquals(80.0, manager.calculateAverage("Avi"));
        assertEquals(40.0, manager.calculateAverage("Rahul"));
    }

    @Test
    void averagesCalculatedCorrectlyPerStudent() {
        MultiStudentGradeManager manager = new MultiStudentGradeManager();

        manager.addStudent("Avi");
        manager.addMarks("Avi", 50);
        manager.addMarks("Avi", 70);

        assertEquals(60.0, manager.calculateAverage("Avi"));
    }

    @Test
    void resultWorksCorrectlyForEachStudent() {
        MultiStudentGradeManager manager = new MultiStudentGradeManager();

        manager.addStudent("Avi");
        manager.addMarks("Avi", 60);

        manager.addStudent("Rahul");
        manager.addMarks("Rahul", 20);

        assertEquals("PASS", manager.getResult("Avi"));
        assertEquals("FAIL", manager.getResult("Rahul"));
    }

    @Test
    void addingMarksToNonExistentStudentThrowsException() {
        MultiStudentGradeManager manager = new MultiStudentGradeManager();

        assertThrows(IllegalArgumentException.class, () -> {
            manager.addMarks("Unknown", 50);
        });
    }

    @Test
    void getTopperReturnsCorrectStudent() {
        MultiStudentGradeManager manager = new MultiStudentGradeManager();

        manager.addStudent("Avi");
        manager.addMarks("Avi", 60);

        manager.addStudent("Rahul");
        manager.addMarks("Rahul", 90);

        manager.addStudent("Neha");
        manager.addMarks("Neha", 70);

        assertEquals("Rahul", manager.getTopper());
    }

    @Test
    void noStudentsAddedThrowsException() {
        MultiStudentGradeManager manager = new MultiStudentGradeManager();

        assertThrows(IllegalStateException.class, manager::getTopper);
    }

}