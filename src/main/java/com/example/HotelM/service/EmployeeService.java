package com.example.HotelM.service;

import com.example.HotelM.dto.EmployeeRegisterRequest;
import com.example.HotelM.entity.Employee;
import com.example.HotelM.exception.UsernameAlreadyExistsException;
import com.example.HotelM.repository.EmployeeRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;

    public EmployeeService(EmployeeRepository employeeRepository, PasswordEncoder passwordEncoder) {
        this.employeeRepository = employeeRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Employee registerEmployee(EmployeeRegisterRequest request) {
        if (employeeRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new UsernameAlreadyExistsException("Username already exists: " + request.getUsername());
        }

        if (employeeRepository.findByTelephone(request.getTelephone()).isPresent()) {
            throw new UsernameAlreadyExistsException("Telephone already exists: " + request.getTelephone());
        }

        if (employeeRepository.findByNic(request.getNic()).isPresent()) {
            throw new UsernameAlreadyExistsException("NIC already exists: " + request.getNic());
        }

        Employee emp = new Employee();
        emp.setUsername(request.getUsername());
        emp.setPassword(passwordEncoder.encode(request.getPassword()));
        emp.setName(request.getName());
        emp.setAge(request.getAge());
        emp.setTelephone(request.getTelephone());
        emp.setNic(request.getNic());
        emp.setAddress(request.getAddress());
        emp.setRole(request.getRole());

        return employeeRepository.save(emp);
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Optional<Employee> getEmployeeById(int id) {
        return employeeRepository.findById(id);
    }

    public Employee updateEmployee(int id, EmployeeRegisterRequest dto) {
        Optional<Employee> optional = employeeRepository.findById(id);
        if (optional.isEmpty()) return null;

        Employee emp = optional.get();

        if (dto.getUsername() != null && !dto.getUsername().equals(emp.getUsername())) {
            employeeRepository.findByUsername(dto.getUsername()).ifPresent(existing -> {
                throw new UsernameAlreadyExistsException("Username already exists: " + dto.getUsername());
            });
            emp.setUsername(dto.getUsername());
        }

        if (dto.getTelephone() != null && !dto.getTelephone().equals(emp.getTelephone())) {
            employeeRepository.findByTelephone(dto.getTelephone()).ifPresent(existing -> {
                throw new UsernameAlreadyExistsException("Telephone already exists: " + dto.getTelephone());
            });
            emp.setTelephone(dto.getTelephone());
        }

        if (dto.getNic() != null && !dto.getNic().equals(emp.getNic())) {
            employeeRepository.findByNic(dto.getNic()).ifPresent(existing -> {
                throw new UsernameAlreadyExistsException("NIC already exists: " + dto.getNic());
            });
            emp.setNic(dto.getNic());
        }

        if (dto.getPassword() != null) {
            emp.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        if (dto.getName() != null) emp.setName(dto.getName());
        if (dto.getAge() != 0) emp.setAge(dto.getAge());
        if (dto.getAddress() != null) emp.setAddress(dto.getAddress());
        if (dto.getRole() != null) emp.setRole(dto.getRole());

        return employeeRepository.save(emp);
    }

    public void deleteEmployee(int id) {
        employeeRepository.deleteById(id);
    }
    public List<Employee> getEmployeesByRole(String role) {
        return employeeRepository.findByRole(role);
    }

}
