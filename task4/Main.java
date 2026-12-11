package task4;

public class Main {
    public static void main(String[] args) {
        Student first = new Student("Виктория Лебедева", 240);
        Student second = new Student("Денис Крылов", 315);
        Student third = new Student("Алексей Фомин", 240);

        printComparison(first, second);
        printComparison(first, third);
        printComparison(second, first);
    }

    private static void printComparison(Student a, Student b) {
        int result = a.compareTo(b);
        String explanation;

        if (result < 0) {
            explanation = "первый студент стоит раньше";
        } else if (result > 0) {
            explanation = "первый студент стоит позже";
        } else {
            explanation = "идентификационные номера равны";
        }

        System.out.println(a + " / " + b + " -> " + explanation);
    }
}
