package com.example.HotelM.config;

import com.example.HotelM.entity.Admin;
import com.example.HotelM.entity.Employee;
import com.example.HotelM.repository.AdminRepository;
import com.example.HotelM.repository.EmployeeRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final AdminRepository adminRepository;
    private final EmployeeRepository employeeRepository;

    public UserDetailsServiceImpl(AdminRepository adminRepository, EmployeeRepository employeeRepository) {
        this.adminRepository = adminRepository;
        this.employeeRepository = employeeRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Admin admin = adminRepository.findByUsername(username).orElse(null);
        if (admin != null) {
            GrantedAuthority authority = new SimpleGrantedAuthority("ROLE_ADMIN");
            return new User(admin.getUsername(), admin.getPassword(), Collections.singletonList(authority));
        }

        Employee employee = employeeRepository.findByUsername(username).orElse(null);
        if (employee != null) {
            GrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + employee.getRole().toUpperCase());
            return new User(employee.getUsername(), employee.getPassword(), Collections.singletonList(authority));
        }

        throw new UsernameNotFoundException("User not found with username: " + username);
    }
}
