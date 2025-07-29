package com.AWS.Figma.Service;

import com.AWS.Figma.DTO.EmployeeReqDto;
import com.AWS.Figma.DTO.EmployeeResDto;

import java.util.List;

public interface EmployeeService {
    EmployeeResDto addEmployee(EmployeeReqDto reqDto);
    EmployeeResDto getEmployeeById(Long id);
    EmployeeResDto updateEmployee(Long id, EmployeeReqDto reqDto);
    void deleteEmployee(Long id);
    List<EmployeeResDto> getAllEmployees();
} 