package com.anshi.springboot.project.dao;

import com.anshi.springboot.project.entity.Employee;

import java.util.*;

public interface EmployeeDAO {

    List<Employee> findAll();

    Employee findById(int id);

    Employee save(Employee theEmployee);

    void deleteEmployeeById(int theId);

}
