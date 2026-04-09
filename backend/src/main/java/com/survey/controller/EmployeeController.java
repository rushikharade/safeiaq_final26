package com.survey.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.survey.dto.EmployeeDTO;
import com.survey.entity.Employee;
import com.survey.services.EmployeeService;

@RestController
@RequestMapping("/employees")
@CrossOrigin("*")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;
    
    @Autowired
    private ModelMapper modelMapper;

    @GetMapping("/dto")
    public List<EmployeeDTO> getAllEmployees() {
        List<EmployeeDTO> employees = employeeService.allemps();
        return employees.stream()
                .map(employee -> modelMapper.map(employee, EmployeeDTO.class))
                .collect(Collectors.toList());
    }

    @GetMapping("/all-employees")
    public List<EmployeeDTO> getAllEmployees1() {
        List<EmployeeDTO> employees = employeeService.getAllAvailableEmployee();
        return employees.stream()
                .map(employee -> modelMapper.map(employee, EmployeeDTO.class))
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable int id) {
        return employeeService.getEmployeeById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id " + id));
    }

    @PostMapping("/save")
    public Employee addEmployee(@RequestBody Employee employee) {
        return employeeService.saveEmployee(employee);
    }

    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable int id, @RequestBody Employee updatedEmployee) {
        updatedEmployee.setId(id);
        return employeeService.saveEmployee(updatedEmployee);
    }

    @DeleteMapping("/{id}")
    public void deleteEmployee(@PathVariable int id) {
        employeeService.deleteEmployee(id);
    }

    @PostMapping("/saveInTeam")
    public String saveEmployeesInTeam(@RequestBody List<Integer> employeeIds, @RequestParam int userId, @RequestParam("file") MultipartFile imageFile) {
        return employeeService.saveEmployeeInTeam(employeeIds, userId, imageFile);
    }

    @PostMapping("/api/intArray")
    public String handleIntArray(@RequestBody int[] numbers) {
        return null;
    }
}
