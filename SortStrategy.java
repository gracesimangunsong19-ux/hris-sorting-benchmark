/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package belajar.coding.employee;

/**
 *
 * @author DeLL
 */
import java.util.List;

public interface SortStrategy {
    SortResult sortByDepartment(List<Employee> employees);
    String getName();
}