package com.AWS.Figma.DTO;

import com.AWS.Figma.Entity.Employee;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
public class EmployeeReqDto {
    private String name;
    private String department;
    private String designation;
    private Double salary;
    private LocalDate joiningDate;

    public Employee toEntity() {
        Employee employee = new Employee();
        employee.setName(this.name);
        employee.setDepartment(this.department);
        employee.setDesignation(this.designation);
        employee.setSalary(this.salary);
        employee.setJoiningDate(this.joiningDate);
        employee.setDeleted(true);
        return employee;
    }
} 