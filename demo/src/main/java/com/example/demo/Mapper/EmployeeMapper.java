package com.example.demo.Mapper;


import com.example.demo.DTO.EmployeeDTO;
import com.example.demo.Model.Employee;

public class EmployeeMapper {

    public static EmployeeDTO toDTO(Employee employee){
        return new EmployeeDTO(employee.getId(),employee.getName(), employee.getDepartment(), employee.getBaseSalary(), employee.getJobTitle(), employee.getJoiningDate());
    }

    public static Employee toEntity(EmployeeDTO employeeDTO){
        return new Employee(employeeDTO.getId(), employeeDTO.getName(), employeeDTO.getDepartment(), employeeDTO.getBaseSalary(), employeeDTO.getJobTitle(), employeeDTO.getJoiningDate());
    }
}