package com.app;

public class Student {
    private int[] marks = new int[5];

    public Student(int[] marks) {
        this.marks = marks;
    }

    public int getTotal() {
        int total = 0;
        for (int m : marks) total += m;
        return total;
    }

    public double getPercentage() {
        return getTotal() / 5.0;
    }

    public char getGrade() {
        double percent = getPercentage();

        if (percent >= 90) return 'A';
        else if (percent >= 75) return 'B';
        else return 'C';
    }
}
