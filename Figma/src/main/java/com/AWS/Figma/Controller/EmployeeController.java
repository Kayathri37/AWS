package com.AWS.Figma.Controller;

import com.AWS.Figma.DTO.EmployeeReqDto;
import com.AWS.Figma.DTO.EmployeeResDto;
import com.AWS.Figma.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    @PostMapping("add")
    public ResponseEntity<EmployeeResDto> addEmployee(@RequestBody EmployeeReqDto reqDto) {
        EmployeeResDto resDto = employeeService.addEmployee(reqDto);
        return new ResponseEntity<>(resDto, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResDto> getEmployeeById(@PathVariable Long id) {
        EmployeeResDto resDto = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(resDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResDto> updateEmployee(@PathVariable Long id, @RequestBody EmployeeReqDto reqDto) {
        EmployeeResDto resDto = employeeService.updateEmployee(id, reqDto);
        return ResponseEntity.ok(resDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        Void result = null;
        return ResponseEntity.ok(result);
    }

    @GetMapping
    public ResponseEntity<List<EmployeeResDto>> getAllEmployees() {
        List<EmployeeResDto> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(employees);
    }
} 