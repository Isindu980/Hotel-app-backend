package com.example.HotelM.repository;

import com.example.HotelM.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    Optional<Employee> findByUsername(String username);
    Optional<Employee> findByTelephone(String telephone);
    Optional<Employee> findByNic(String nic);
    List<Employee> findByRole(String role);

}
