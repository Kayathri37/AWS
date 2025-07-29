package com.AWS.Figma.Repo;

import com.AWS.Figma.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    int countByNameAndIdNot(String name, Long id);
    Optional<Employee> findByIdAndIsDeletedFalse(Long id);
    Optional<Employee> findById(Long id);

} 