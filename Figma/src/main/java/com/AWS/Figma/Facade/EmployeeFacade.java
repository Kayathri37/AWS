package com.AWS.Figma.Facade;

import com.AWS.Figma.DAO.EmployeeDao;
import com.AWS.Figma.DTO.EmployeeReqDto;
import com.AWS.Figma.Entity.Employee;
import com.AWS.Figma.Repo.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.*;

@Component
public class EmployeeFacade {
    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private EmployeeDao employeeDao;

    public Map<String, String[]> validateForCreate(EmployeeReqDto reqDto) {
        Map<String, String[]> errorMessages = new HashMap<>();
        List<String> nameErrors = new ArrayList<>();
        List<String> salaryErrors = new ArrayList<>();
        if (reqDto.getName() == null || reqDto.getName().isBlank()) {
            nameErrors.add("Name is required.");
        } else {
            int count = employeeRepository.countByNameAndIdNot(reqDto.getName(), 0L);
            if (count > 0) {
                nameErrors.add("Employee name already exists.");
            }
        }
        if (reqDto.getSalary() == null || reqDto.getSalary() <= 0) {
            salaryErrors.add("Salary must be greater than zero.");
        }
        if (!nameErrors.isEmpty()) {
            errorMessages.put("name", nameErrors.toArray(new String[0]));
        }
        if (!salaryErrors.isEmpty()) {
            errorMessages.put("salary", salaryErrors.toArray(new String[0]));
        }
        return errorMessages.isEmpty() ? null : errorMessages;
    }

    public void addEmployee(EmployeeReqDto reqDto) {
        Employee employee = reqDto.toEntity();
        employeeRepository.save(employee);
    }

    public Map<String, String[]> validateForEdit(Long id, EmployeeReqDto reqDto) {
        Map<String, String[]> errorMessages = new HashMap<>();
        List<String> nameErrors = new ArrayList<>();
        if (id != null && id > 0) {
            int count = employeeRepository.countByNameAndIdNot(reqDto.getName(), id);
            if (count > 0) {
                nameErrors.add("Employee name already exists.");
            }
        }
        if (reqDto.getSalary() == null || reqDto.getSalary() <= 0) {
            nameErrors.add("Salary must be greater than zero.");
        }
        if (!nameErrors.isEmpty()) {
            errorMessages.put("name", nameErrors.toArray(new String[0]));
        }
        return errorMessages.isEmpty() ? null : errorMessages;
    }

    public void editEmployee(Long id, EmployeeReqDto reqDto) {
        Optional<Employee> optionalEmployee = employeeRepository.findById(id);
        if (optionalEmployee.isPresent()) {
            Employee employee = optionalEmployee.get();
            employee.setName(reqDto.getName());
            employee.setDepartment(reqDto.getDepartment());
            employee.setDesignation(reqDto.getDesignation());
            employee.setSalary(reqDto.getSalary());
            employee.setJoiningDate(reqDto.getJoiningDate());
            employeeRepository.save(employee);
        }
    }

    public Map<String, String[]> validateForDelete(Long id) {
        Map<String, String[]> errorMessages = new HashMap<>();
        List<String> errors = new ArrayList<>();
        Optional<Employee> optionalEmployee = employeeRepository.findById(id);
        if (optionalEmployee.isEmpty()) {
            errors.add("Employee not found or already deleted.");
        }
        if (!errors.isEmpty()) {
            errorMessages.put("employee", errors.toArray(new String[0]));
        }
        return errorMessages.isEmpty() ? null : errorMessages;
    }

    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
} 