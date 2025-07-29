package com.AWS.Figma.Service;

import com.AWS.Figma.DTO.EmployeeReqDto;
import com.AWS.Figma.DTO.EmployeeResDto;
import com.AWS.Figma.Entity.Employee;
import com.AWS.Figma.Repo.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public EmployeeResDto addEmployee(EmployeeReqDto reqDto) {
        Employee employee = reqDto.toEntity();
        Employee saved = employeeRepository.save(employee);
        return EmployeeResDto.fromEntity(saved);
    }

    @Override
    public EmployeeResDto getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
        return EmployeeResDto.fromEntity(employee);
    }

    @Override
    public EmployeeResDto updateEmployee(Long id, EmployeeReqDto reqDto) {
        Employee employee = employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
        employee.setName(reqDto.getName());
        employee.setDepartment(reqDto.getDepartment());
        employee.setDesignation(reqDto.getDesignation());
        employee.setSalary(reqDto.getSalary());
        employee.setJoiningDate(reqDto.getJoiningDate());
        Employee updated = employeeRepository.save(employee);
        return EmployeeResDto.fromEntity(updated);
    }

//    @Override
//    public void deleteEmployee(Long id) {
//        if (!employeeRepository.existsById(id)) {
//            throw new RuntimeException("Employee not found");
//        }
//        employeeRepository.deleteById(id);
//    }
@Override
public void deleteEmployee(Long id) {
    Employee employee = employeeRepository.findByIdAndIsDeletedFalse(id)
        .orElseThrow(() -> new RuntimeException("Employee not found"));
    employee.setDeleted(true);
    employeeRepository.save(employee);
}

    @Override
    public List<EmployeeResDto> getAllEmployees() {
        return employeeRepository.findAll().stream()
                .map(EmployeeResDto::fromEntity)
                .collect(Collectors.toList());
    }
} 