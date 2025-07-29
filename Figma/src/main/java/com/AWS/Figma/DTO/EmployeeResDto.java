package com.AWS.Figma.DTO;

import com.AWS.Figma.Entity.Employee;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
public class EmployeeResDto {
    private Long id;
    private String name;
    private String department;
    private String designation;
    private Double salary;
    private LocalDate joiningDate;

    public static EmployeeResDto fromEntity(Employee employee) {
        EmployeeResDto dto = new EmployeeResDto();
        dto.setId(employee.getId());
        dto.setName(employee.getName());
        dto.setDepartment(employee.getDepartment());
        dto.setDesignation(employee.getDesignation());
        dto.setSalary(employee.getSalary());
        dto.setJoiningDate(employee.getJoiningDate());
        return dto;
    }
} 