package com.app;

public class GradeCalculator {
    public static void displayResult(Student student) {
        System.out.println("Total Marks: " + student.getTotal());
        System.out.println("Percentage: " + student.getPercentage());
        System.out.println("Grade: " + student.getGrade());
    }
}
