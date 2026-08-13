package com.example.android.recyclerview.employee;

import java.util.LinkedList;
import java.util.List;

public class EmployeeRepository {
    public static List<Employee> getEmployees(){
        List<Employee> employees = new LinkedList<Employee>();

        for(int i = 0; i < 20; i++){
            employees.add(new Employee(i, "Employee " + i));
        }

        return employees;
    }
}
