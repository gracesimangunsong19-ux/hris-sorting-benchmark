/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package belajar.coding.employee;

/**
 *
 * @author DeLL
 */
public class Employee {
    private String departmentType;
    private String title;
    private String supervisor;

    public Employee(String departmentType, String title, String supervisor) {
        this.departmentType = departmentType;
        this.title = title;
        this.supervisor = supervisor;
    }

    public String getDepartmentType() { return departmentType; }
    public String getTitle() { return title; }
    public String getSupervisor() { return supervisor; }

    @Override
    public String toString() {
        return String.format("%-25s | %-30s | %s", departmentType, title, supervisor);
    }
}
