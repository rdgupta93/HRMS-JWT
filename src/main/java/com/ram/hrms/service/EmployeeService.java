package com.ram.hrms.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.ram.hrms.config.JwtFilter;
import com.ram.hrms.config.JwtUtil;
import com.ram.hrms.model.Employee;
import com.ram.hrms.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private JwtUtil jwtUtil;

    final private ObjectMapper objectMapper = new ObjectMapper();

    public JsonNode registerEmployee(Employee employee) {
        ObjectNode response = objectMapper.createObjectNode();

        Employee employee1 = new Employee();
        employee1.setEmail(employee.getEmail());
        employee1.setName(employee.getName());
        employee1.setMobileNo(employee.getMobileNo());
        employee1.setRole(employee.getRole());
        employee1.setPassword(employee.getPassword());

        employeeRepository.save(employee1);

        response.put("status","success");
        response.put("message","employee registration completed");

        return response;
    }

    public Optional<Employee> getByEmail(String email) {
        return employeeRepository.findByEmail(email);
    }

    public JsonNode login(JsonNode jsonNode) {

         ObjectNode response = objectMapper.createObjectNode();

        if(!jsonNode.has("email") || !jsonNode.has("password") || jsonNode.get("email").asText().isEmpty() || jsonNode.get("password").asText().isEmpty()){
            response.put("status","error");
            response.put("message","email or password is missing");
            return response;
        }

        // Validate the email
        String email = jsonNode.get("email").asText();
        Optional<Employee>employee = employeeRepository.findByEmail(email);
        if(employee.isEmpty()){
            response.put("status","error");
            response.put("message","Invalid email");
            return response;
        }

        String password = jsonNode.get("password").asText();
        if(!employee.get().getPassword().equals(password)){
            response.put("status","error");
            response.put("message","Invalid password");
            return response;
        }


        String token = jwtUtil.generateToken(email);
        response.put("status","success");
        response.put("message","successfully logged in");
        response.put("token",token);

        return response;
    }
}
