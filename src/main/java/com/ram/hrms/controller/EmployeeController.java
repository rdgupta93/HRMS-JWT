package com.ram.hrms.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.ram.hrms.model.Employee;
import com.ram.hrms.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/register")
    public JsonNode registerEmployee(@RequestBody Employee employee){
        return employeeService.registerEmployee(employee);
    }

    @PostMapping("/login")
    public JsonNode login(@RequestBody JsonNode jsonNode){
        return employeeService.login(jsonNode);
    }
}
