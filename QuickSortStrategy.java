/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package belajar.coding.employee;

/**
 *
 * @author DeLL
 */
import java.util.List;

public class QuickSortStrategy implements SortStrategy {
    private long comparisons;

    @Override
    public String getName() {
        return "Quick Sort (Rekursif - Last Element Pivot)";
    }

    @Override
    public SortResult sortByDepartment(List<Employee> employees) {
        this.comparisons = 0;
        int n = employees.size();

        long startTime = System.nanoTime();
        if (n > 1) {
            quickSort(employees, 0, n - 1);
        }
        long endTime = System.nanoTime();

        double timeMs = (endTime - startTime) / 1_000_000.0;
        return new SortResult(getName(), n, timeMs, comparisons);
    }

    private void quickSort(List<Employee> list, int low, int high) {
        if (low < high) {
            int pi = partition(list, low, high);
            quickSort(list, low, pi - 1);
            quickSort(list, pi + 1, high);
        }
    }

    // Lomuto partition menggunakan elemen terakhir sebagai pivot
    private int partition(List<Employee> list, int low, int high) {
        String pivotDept = list.get(high).getDepartmentType();
        int i = low - 1;

        for (int j = low; j < high; j++) {
            comparisons++;
            if (list.get(j).getDepartmentType().compareToIgnoreCase(pivotDept) <= 0) {
                i++;
                swap(list, i, j);
            }
        }
        swap(list, i + 1, high);
        return i + 1;
    }

    private void swap(List<Employee> list, int i, int j) {
        Employee temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }
}