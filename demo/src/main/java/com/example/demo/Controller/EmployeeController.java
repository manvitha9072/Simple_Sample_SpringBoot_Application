package com.example.demo.Controller;

import com.example.demo.DTO.EmployeeDTO;
import com.example.demo.EmployeeNotFoundException;
import com.example.demo.Mapper.EmployeeMapper;
import com.example.demo.Model.Employee;
import com.example.demo.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {


    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDTO> getEmployee(@PathVariable int id){

        Employee employee = employeeService.getEmployee(id);
        if (employee == null) {
            throw new EmployeeNotFoundException("Employee not found with ID: " + id);
        }
        return ResponseEntity.ok(EmployeeMapper.toDTO(employee));
    }

    @GetMapping
    public List<EmployeeDTO> getEmployeeList(){
        return employeeService.getEmployeeList().stream()
                .map(EmployeeMapper::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/payroll")
    public ResponseEntity<Double> calculatePayroll(@RequestParam int id){
        return ResponseEntity.ok(employeeService.calculatePayroll(id));
    }

    @PostMapping
    public ResponseEntity<String> createEmployee(@RequestBody EmployeeDTO employeeDTO){
        Employee employee = EmployeeMapper.toEntity(employeeDTO);
        employeeService.createEmployee(employee);
        return ResponseEntity.ok("Employee Added successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateEmployee(@PathVariable int id, @RequestBody EmployeeDTO employeeDTO){
        Employee employee = EmployeeMapper.toEntity(employeeDTO);
        employeeService.updateEmployee(id, employee);
        return ResponseEntity.ok("Updated Successfully");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable int id){
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok("Deleted Successfully");
    }



}
