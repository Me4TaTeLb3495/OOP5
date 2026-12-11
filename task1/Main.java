package task1;

import java.util.Arrays;

public class Main {
    // Сортировка вставками по возрастанию идентификационного номера.
    public static void insertionSort(Student[] group) {
        for (int i = 1; i < group.length; i++) {
            Student selected = group[i];
            int position = i - 1;

            while (position >= 0
                    && group[position].getIdNumber() > selected.getIdNumber()) {
                group[position + 1] = group[position];
                position--;
            }
            group[position + 1] = selected;
        }
    }

    public static void main(String[] args) {
        Student[] group = {
            new Student("Мария Кузнецова", 418),
            new Student("Илья Смирнов", 205),
            new Student("Дарья Волкова", 367),
            new Student("Павел Орлов", 142)
        };

        System.out.println("Исходный список:");
        Arrays.stream(group).forEach(System.out::println);

        insertionSort(group);

        System.out.println("\nПосле сортировки вставками:");
        Arrays.stream(group).forEach(System.out::println);
    }
}
