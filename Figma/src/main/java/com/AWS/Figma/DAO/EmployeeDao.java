package com.AWS.Figma.DAO;

import com.AWS.Figma.Entity.Employee;
import com.AWS.Figma.Query.EmployeeQuery;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public class EmployeeDao {
    @PersistenceContext
    private EntityManager entityManager;

    public Optional<Employee> findById(Long employeeId) {
        String sql = EmployeeQuery.FIND_EMPLOYEE_BY_ID;
        return Optional.ofNullable((Employee) entityManager.createNativeQuery(sql, Employee.class)
                .setParameter("employee_id", employeeId)
                .getSingleResult());
    }

    public int countByNameAndIdNot(String name, Long employeeId) {
        String sql = EmployeeQuery.CHECK_EMPLOYEE_NAME_DUPLICATE;
        return ((Number) entityManager.createNativeQuery(sql)
                .setParameter("name", name)
                .setParameter("employeeId", employeeId)
                .getSingleResult()).intValue();
    }

    public int checkEmployeeIdExists(Long employeeId) {
        String sql = EmployeeQuery.CHECK_EMPLOYEE_ID_EXISTS;
        Query query = entityManager.createNativeQuery(sql)
                .setParameter("employee_id", employeeId);
        return ((Number) query.getSingleResult()).intValue();
    }
} 