
package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final List<Student> students = new ArrayList<>();
    private static final List<Subject> subjects = new ArrayList<>();
    private static final List<Grade> grades = new ArrayList<>();

    private static int studentId = 1;
    private static int subjectId = 1;

    public static void main(String[] args) {

        boolean running = true;

        while (running) {
            System.out.println("\n========== SCHOOL JOURNAL — FEATURE ==========");
            System.out.println("1. Добавить ученика");
            System.out.println("2. Добавить предмет");
            System.out.println("3. Выставить оценку");
            System.out.println("4. Показать учеников");
            System.out.println("5. Показать предметы");
            System.out.println("6. Поиск оценок по ученику");
            System.out.println("7. Фильтрация учеников по среднему баллу");
            System.out.println("8. Показать все оценки");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");

            int choice = readInt();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> addSubject();
                case 3 -> addGrade();
                case 4 -> showStudents();
                case 5 -> showSubjects();
                case 6 -> searchGrades();
                case 7 -> filterStudents();
                case 8 -> showAllGrades();
                case 0 -> {
                    running = false;
                    System.out.println("Работа программы завершена.");
                }
                default -> System.out.println("Неверный пункт меню!");
            }
        }
    }

    private static void addStudent() {
        System.out.print("Введите имя: ");
        String firstName = scanner.nextLine();

        System.out.print("Введите фамилию: ");
        String lastName = scanner.nextLine();

        System.out.print("Введите класс: ");
        String className = scanner.nextLine();

        if (firstName.isBlank() || lastName.isBlank() || className.isBlank()) {
            System.out.println("Все поля должны быть заполнены!");
            return;
        }

        Student student = new Student(
                studentId++, firstName, lastName, className
        );

        students.add(student);

        System.out.println("Ученик успешно добавлен!");
    }

    private static void addSubject() {
        System.out.print("Введите название предмета: ");
        String name = scanner.nextLine();

        if (name.isBlank()) {
            System.out.println("Название предмета не может быть пустым!");
            return;
        }

        subjects.add(new Subject(subjectId++, name));

        System.out.println("Предмет успешно добавлен!");
    }

    private static void addGrade() {
        if (students.isEmpty() || subjects.isEmpty()) {
            System.out.println("Сначала добавьте учеников и предметы!");
            return;
        }

        showStudents();
        System.out.print("Введите ID ученика: ");
        int id = readInt();

        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Ученик не найден!");
            return;
        }

        showSubjects();
        System.out.print("Введите ID предмета: ");
        int subjectId = readInt();

        Subject subject = findSubject(subjectId);

        if (subject == null) {
            System.out.println("Предмет не найден!");
            return;
        }

        System.out.print("Введите оценку (1-10): ");
        int value = readInt();

        if (value < 1 || value > 10) {
            System.out.println("Оценка должна быть от 1 до 10!");
            return;
        }

        grades.add(new Grade(student, subject, value));

        System.out.println("Оценка успешно выставлена!");
    }

    private static void showStudents() {
        System.out.println("\n--- Список учеников ---");

        if (students.isEmpty()) {
            System.out.println("Список учеников пуст.");
            return;
        }

        for (Student student : students) {
            System.out.println(student);
        }
    }

    private static void showSubjects() {
        System.out.println("\n--- Список предметов ---");

        if (subjects.isEmpty()) {
            System.out.println("Список предметов пуст.");
            return;
        }

        for (Subject subject : subjects) {
            System.out.println(subject);
        }
    }

    private static void searchGrades() {
        if (students.isEmpty()) {
            System.out.println("Нет зарегистрированных учеников.");
            return;
        }

        showStudents();

        System.out.print("Введите ID ученика: ");
        int id = readInt();

        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Ученик не найден!");
            return;
        }

        System.out.println("\nОценки ученика: " + student);

        boolean found = false;

        for (Grade grade : grades) {
            if (grade.getStudent().getId() == id) {
                System.out.println(grade);
                found = true;
            }
        }

        if (!found) {
            System.out.println("У ученика пока нет оценок.");
        }

        double average = calculateAverage(student);

        System.out.printf("Средний балл: %.2f%n", average);
    }

    private static void filterStudents() {
        if (students.isEmpty()) {
            System.out.println("Список учеников пуст.");
            return;
        }

        System.out.print("Введите минимальный средний балл: ");
        double minAverage = readDouble();

        if (minAverage < 0 || minAverage > 10) {
            System.out.println("Введите значение от 0 до 10!");
            return;
        }

        System.out.println("\nУченики со средним баллом не ниже " + minAverage);

        boolean found = false;

        for (Student student : students) {
            double average = calculateAverage(student);

            if (average >= minAverage && hasGrades(student)) {
                System.out.printf("%s | Средний балл: %.2f%n",
                        student, average);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Подходящих учеников не найдено.");
        }
    }

    private static void showAllGrades() {
        System.out.println("\n--- Все оценки ---");

        if (grades.isEmpty()) {
            System.out.println("Оценок пока нет.");
            return;
        }

        for (Grade grade : grades) {
            System.out.println(grade);
        }
    }

    private static double calculateAverage(Student student) {
        int sum = 0;
        int count = 0;

        for (Grade grade : grades) {
            if (grade.getStudent().getId() == student.getId()) {
                sum += grade.getValue();
                count++;
            }
        }

        if (count == 0) {
            return 0;
        }

        return (double) sum / count;
    }

    private static boolean hasGrades(Student student) {
        for (Grade grade : grades) {
            if (grade.getStudent().getId() == student.getId()) {
                return true;
            }
        }
        return false;
    }

    private static Student findStudent(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    private static Subject findSubject(int id) {
        for (Subject subject : subjects) {
            if (subject.getId() == id) {
                return subject;
            }
        }
        return null;
    }

    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Введите целое число: ");
            }
        }
    }

    private static double readDouble() {
        while (true) {
            try {
                return Double.parseDouble(
                        scanner.nextLine().replace(',', '.')
                );
            } catch (NumberFormatException e) {
                System.out.print("Введите число: ");
            }
        }
    }
}
