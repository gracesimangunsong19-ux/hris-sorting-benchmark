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

public class SelectionSortStrategy implements SortStrategy {
    @Override
    public String getName() {
        return "Selection Sort (Iteratif)";
    }

    @Override
    public SortResult sortByDepartment(List<Employee> employees) {
        int n = employees.size();
        long comparisons = 0;

        long startTime = System.nanoTime();

        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                comparisons++;
                if (employees.get(j).getDepartmentType()
                        .compareToIgnoreCase(employees.get(minIdx).getDepartmentType()) < 0) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                Employee temp = employees.get(i);
                employees.set(i, employees.get(minIdx));
                employees.set(minIdx, temp);
            }
        }

        long endTime = System.nanoTime();
        double timeMs = (endTime - startTime) / 1_000_000.0;

        return new SortResult(getName(), n, timeMs, comparisons);
    }
}