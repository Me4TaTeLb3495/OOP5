package task1;

public class Student {
    private final String fullName;
    private final int idNumber;

    public Student(String fullName, int idNumber) {
        this.fullName = fullName;
        this.idNumber = idNumber;
    }

    public int getIdNumber() {
        return idNumber;
    }

    @Override
    public String toString() {
        return fullName + " (номер: " + idNumber + ")";
    }
}
