package com.modart00.barber_system.service;

import com.modart00.barber_system.dto.request.EmployeeRequest;
import com.modart00.barber_system.dto.response.EmployeeResponse;
import com.modart00.barber_system.entity.Employee;
import com.modart00.barber_system.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public EmployeeResponse addEmployee(EmployeeRequest request) {

        Employee employee = new Employee();

        employee.setName(request.getName());
        employee.setSpecialty(request.getSpecialty());
        employee.setSalary(request.getSalary());

        Employee savedEmployee = employeeRepository.save(employee);

        return new EmployeeResponse(
                savedEmployee.getId(),
                savedEmployee.getName(),
                savedEmployee.getSpecialty(),
                savedEmployee.getSalary()
        );
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Employee findById(Long id) {
        return employeeRepository.findById(id)
                .orElse(null);
    }

    public void deleteById(Long id) {
        employeeRepository.deleteById(id);
    }
}
