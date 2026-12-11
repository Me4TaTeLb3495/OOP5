package task2;

import java.util.Comparator;

public class SortingStudentsByGPA implements Comparator<Student> {
    // От большего среднего балла к меньшему.
    @Override
    public int compare(Student first, Student second) {
        return Double.compare(second.getAverageScore(), first.getAverageScore());
    }

    public void quickSort(Student[] data) {
        if (data == null || data.length < 2) {
            return;
        }
        quickSort(data, 0, data.length - 1);
    }

    private void quickSort(Student[] data, int low, int high) {
        int left = low;
        int right = high;
        Student pivot = data[low + (high - low) / 2];

        while (left <= right) {
            while (compare(data[left], pivot) < 0) {
                left++;
            }
            while (compare(data[right], pivot) > 0) {
                right--;
            }
            if (left <= right) {
                Student swap = data[left];
                data[left] = data[right];
                data[right] = swap;
                left++;
                right--;
            }
        }

        if (low < right) {
            quickSort(data, low, right);
        }
        if (left < high) {
            quickSort(data, left, high);
        }
    }
}
