package org.example;
import java.util.HashMap;
import java.util.Map;
public class MultiStudentGradeManager {
    private final Map<String, studentgradecalculator> students = new HashMap<>();

    public void addStudent(String name) {
        if (students.containsKey(name)) {
            throw new IllegalArgumentException("Student already exists");
        }
        students.put(name, new studentgradecalculator());
    }

    public void addMarks(String name, int marks) {
        studentgradecalculator calc = students.get(name);
        if (calc == null) {
            throw new IllegalArgumentException("Student not found");
        }
        calc.addMarks(marks);
    }

    public double calculateAverage(String name) {
        studentgradecalculator calc = students.get(name);
        if (calc == null) {
            throw new IllegalArgumentException("Student not found");
        }
        return calc.calculateAverage();
    }

    public String getResult(String name) {
        studentgradecalculator calc = students.get(name);
        if (calc == null) {
            throw new IllegalArgumentException("Student not found");
        }
        return calc.getResult();
    }

    public String getTopper() {
        if (students.isEmpty()) {
            throw new IllegalStateException("No students added");
        }

        String topper = null;
        double highestAvg = -1;

        for (Map.Entry<String, studentgradecalculator> entry : students.entrySet()) {
            double avg = entry.getValue().calculateAverage();
            if (avg > highestAvg) {
                highestAvg = avg;
                topper = entry.getKey();
            }
        }
        return topper;
    }
}
