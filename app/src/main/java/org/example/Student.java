package org.example;

public class Student {
    private String surname;
    private String name;
    private String electiveCourse;
    private int grade;

    public Student(String surname, String name, String electiveCourse, int grade) {
        this.surname = surname;
        this.name = name;
        this.electiveCourse = electiveCourse;
        this.grade = grade;
    }

    public int getGrade() {
        return grade;
    }

    public String getSurname() {
        return surname;
    }

    @Override
    public String toString() {
        return String.format("%12s  %10s  %12s  %2d", surname, name, electiveCourse, grade);
    }
}
