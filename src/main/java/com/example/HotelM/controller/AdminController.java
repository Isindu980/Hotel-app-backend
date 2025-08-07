package com.example.HotelM.controller;

import com.example.HotelM.dto.AdminRegisterRequest;
import com.example.HotelM.dto.EmployeeRegisterRequest;
import com.example.HotelM.entity.Admin;
import com.example.HotelM.entity.Employee;
import com.example.HotelM.service.AdminService;
import com.example.HotelM.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;
    private final EmployeeService employeeService;

    public AdminController(AdminService adminService, EmployeeService employeeService) {
        this.adminService = adminService;
        this.employeeService = employeeService;
    }

    @PostMapping("/register")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Admin> registerAdmin(@RequestBody AdminRegisterRequest request) {
        Admin admin = adminService.registerAdmin(request);
        return ResponseEntity.ok(admin);
    }

    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Admin>> getAllAdmins() {
        return ResponseEntity.ok(adminService.getAllAdmins());
    }

    @GetMapping("/{aid}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Admin> getAdminById(@PathVariable int aid) {
        return ResponseEntity.ok(adminService.getAdminByAid(aid));
    }

    @PutMapping("/{aid}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Admin> updateAdmin(@PathVariable int aid, @RequestBody AdminRegisterRequest request) {
        Admin updated = adminService.updateAdmin(aid, request);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{aid}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteAdmin(@PathVariable int aid) {
        adminService.deleteAdmin(aid);
        return ResponseEntity.ok("Admin deleted successfully");
    }

    @PostMapping("/add-employee")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Employee> registerEmployee(@RequestBody EmployeeRegisterRequest request) {
        Employee employee = employeeService.registerEmployee(request);
        return ResponseEntity.ok(employee);
    }

    @GetMapping("/employees")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Employee>> getAllEmployees() {
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    @GetMapping("/employees/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable int id) {
        return employeeService.getEmployeeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/employees/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Employee> updateEmployee(@PathVariable int id, @RequestBody EmployeeRegisterRequest request) {
        Employee updated = employeeService.updateEmployee(id, request);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/employees/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteEmployee(@PathVariable int id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/roomboys")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPTIONIST')")
    public ResponseEntity<List<Employee>> getAllRoomBoys() {
        return ResponseEntity.ok(employeeService.getEmployeesByRole("ROOMBOY"));
    }
}
