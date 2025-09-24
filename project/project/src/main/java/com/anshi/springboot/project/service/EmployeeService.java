package com.anshi.springboot.project.service;

import com.anshi.springboot.project.entity.Employee;
import org.springframework.stereotype.Service;

import java.util.List;


public interface EmployeeService {

    List<Employee> findAll();

    Employee findById(int id);

    Employee save(Employee theEmployee);

    void deleteEmployeeById(int theId);
}
