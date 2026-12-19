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

public class HRISSorter {
    private SortStrategy strategy;

    public HRISSorter(SortStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(SortStrategy strategy) {
        this.strategy = strategy;
    }

    public SortResult executeSort(List<Employee> employees) {
        return strategy.sortByDepartment(employees);
    }
}