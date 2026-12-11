package task3;

import java.util.Arrays;

public class Main {
    // Сначала объединяем два массива, затем сортируем результат слиянием.
    public static Student[] mergeStudentLists(Student[] first, Student[] second) {
        Student[] combined = new Student[first.length + second.length];
        System.arraycopy(first, 0, combined, 0, first.length);
        System.arraycopy(second, 0, combined, first.length, second.length);

        Student[] buffer = new Student[combined.length];
        mergeSort(combined, buffer, 0, combined.length);
        return combined;
    }

    private static void mergeSort(Student[] data, Student[] buffer,
                                  int start, int end) {
        if (end - start < 2) {
            return;
        }

        int middle = start + (end - start) / 2;
        mergeSort(data, buffer, start, middle);
        mergeSort(data, buffer, middle, end);
        merge(data, buffer, start, middle, end);
    }

    private static void merge(Student[] data, Student[] buffer,
                              int start, int middle, int end) {
        int firstIndex = start;
        int secondIndex = middle;
        int targetIndex = start;

        while (firstIndex < middle && secondIndex < end) {
            if (data[firstIndex].getIdNumber()
                    <= data[secondIndex].getIdNumber()) {
                buffer[targetIndex++] = data[firstIndex++];
            } else {
                buffer[targetIndex++] = data[secondIndex++];
            }
        }

        while (firstIndex < middle) {
            buffer[targetIndex++] = data[firstIndex++];
        }
        while (secondIndex < end) {
            buffer[targetIndex++] = data[secondIndex++];
        }

        for (int i = start; i < end; i++) {
            data[i] = buffer[i];
        }
    }

    public static void main(String[] args) {
        Student[] morningGroup = {
            new Student("София Андреева", 312),
            new Student("Тимур Павлов", 128),
            new Student("Никита Громов", 451)
        };
        Student[] eveningGroup = {
            new Student("Полина Захарова", 276),
            new Student("Артём Васильев", 193),
            new Student("Ева Николаева", 509)
        };

        Student[] allStudents = mergeStudentLists(morningGroup, eveningGroup);

        System.out.println("Общий список после сортировки слиянием:");
        Arrays.stream(allStudents).forEach(System.out::println);
    }
}
