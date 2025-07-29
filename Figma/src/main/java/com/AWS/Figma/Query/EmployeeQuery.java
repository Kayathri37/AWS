package com.AWS.Figma.Query;

public class EmployeeQuery {
    public static final String FIND_EMPLOYEE_BY_ID = """
        SELECT * FROM Employees WHERE employee_id = :employee_id
    """;

    public static final String CHECK_EMPLOYEE_NAME_DUPLICATE = """
        SELECT COUNT(*) FROM Employees WHERE name = :name AND employee_id != :employeeId
    """;

    public static final String CHECK_EMPLOYEE_ID_EXISTS = """
        SELECT COUNT(1) FROM Employees WHERE employee_id = :employee_id
    """;
} 