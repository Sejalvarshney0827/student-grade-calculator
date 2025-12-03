package com.app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GradeCalculatorTest {

    @Test
    void testGradeA() {
        int[] marks = {95, 92, 90, 94, 96};
        Student s = new Student(marks);
        assertEquals('A', s.getGrade());
    }

    @Test
    void testGradeB() {
        int[] marks = {80, 78, 75, 79, 82};
        Student s = new Student(marks);
        assertEquals('B', s.getGrade());
    }

    @Test
    void testGradeC() {
        int[] marks = {60, 58, 62, 55, 59};
        Student s = new Student(marks);
        assertEquals('C', s.getGrade());
    }
}
