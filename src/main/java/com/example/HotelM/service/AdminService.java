package com.example.HotelM.service;

import com.example.HotelM.dto.AdminRegisterRequest;
import com.example.HotelM.entity.Admin;
import com.example.HotelM.repository.AdminRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminService(AdminRepository adminRepository, PasswordEncoder passwordEncoder) {
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Admin registerAdmin(AdminRegisterRequest request) {
        Admin admin = new Admin();
        admin.setUsername(request.getUsername());
        admin.setPassword(passwordEncoder.encode(request.getPassword()));
        return adminRepository.save(admin);
    }

    public List<Admin> getAllAdmins() {
        return adminRepository.findAll();
    }

    public Admin getAdminByAid(int aid) {
        return adminRepository.findById(aid)
                .orElseThrow(() -> new RuntimeException("Admin not found"));
    }

    public Admin updateAdmin(int aid, AdminRegisterRequest request) {
        Admin admin = adminRepository.findById(aid)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        if (request.getUsername() != null && !request.getUsername().isEmpty()) {
            admin.setUsername(request.getUsername());
        }
        if (request.getPassword() != null && !request.getPassword().isEmpty()) {
            admin.setPassword(passwordEncoder.encode(request.getPassword()));
        }

        return adminRepository.save(admin);
    }

    public void deleteAdmin(int aid) {
        if (aid == 1) {
            throw new RuntimeException("Main admin cannot be deleted");
        }
        Admin admin = adminRepository.findById(aid)
                .orElseThrow(() -> new RuntimeException("Admin not found"));
        adminRepository.delete(admin);
    }
}
