package com.example.employeerestapi.services;

import com.example.employeerestapi.models.Employee;
import jakarta.ejb.Stateless;
import java.util.*;

@Stateless
public class EmployeeService {

    private static Map<Integer, Employee> EmployeeMap = new HashMap<>();
    private static int currentId = 1;

    public List<Employee> getAll() {
        return new ArrayList<>(EmployeeMap.values());
    }

    public Employee getById(int id) {
        return EmployeeMap.get(id);
    }

    public Employee create(Employee employee) {
        employee.setId(currentId++);
        EmployeeMap.put(employee.getId(), employee);
        return employee;
    }

    public Employee update(int id, Employee employee) {
        if (!EmployeeMap.containsKey(id)) return null;
        employee.setId(id);
        EmployeeMap.put(id, employee);
        return employee;
    }

    public boolean delete(int id) {
        return EmployeeMap.remove(id) != null;
    }
}

