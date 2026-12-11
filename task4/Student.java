package task4;

public class Student implements Comparable<Student> {
    private final String fullName;
    private final int idNumber;

    public Student(String fullName, int idNumber) {
        this.fullName = fullName;
        this.idNumber = idNumber;
    }

    // Естественный порядок объектов Student задаётся по ID.
    @Override
    public int compareTo(Student another) {
        if (another == null) {
            throw new NullPointerException("Сравниваемый студент не задан");
        }
        return Integer.compare(this.idNumber, another.idNumber);
    }

    @Override
    public String toString() {
        return fullName + " (ID " + idNumber + ")";
    }
}
