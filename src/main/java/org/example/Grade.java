
package org.example;

public class Grade {
    private Student student;
    private Subject subject;
    private int value;

    public Grade(Student student, Subject subject, int value) {
        this.student = student;
        this.subject = subject;
        this.value = value;
    }

    public Student getStudent() {
        return student;
    }

    public Subject getSubject() {
        return subject;
    }

    public int getValue() {
        return value;
    }

    @Override
    public String toString() {
        return student.getLastName() + " " +
                subject.getName() + ": " + value;
    }
}
