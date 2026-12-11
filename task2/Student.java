package task2;

public class Student {
    private final String fullName;
    private final double averageScore;

    public Student(String fullName, double averageScore) {
        this.fullName = fullName;
        this.averageScore = averageScore;
    }

    public double getAverageScore() {
        return averageScore;
    }

    @Override
    public String toString() {
        return fullName + " — средний балл: " + averageScore;
    }
}
