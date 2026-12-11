package task2;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Екатерина Белова", 4.2),
            new Student("Максим Егоров", 3.7),
            new Student("Алина Фёдорова", 4.8),
            new Student("Роман Захаров", 4.5),
            new Student("Ольга Миронова", 3.9)
        };

        System.out.println("До быстрой сортировки:");
        Arrays.stream(students).forEach(System.out::println);

        new SortingStudentsByGPA().quickSort(students);

        System.out.println("\nРезультат (по убыванию среднего балла):");
        Arrays.stream(students).forEach(System.out::println);
    }
}
