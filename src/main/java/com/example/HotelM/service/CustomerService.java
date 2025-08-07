package com.example.HotelM.service;

import com.example.HotelM.dto.CustomerDTO;
import com.example.HotelM.entity.Customer;
import com.example.HotelM.exception.EmailAlreadyExistsException;
import com.example.HotelM.exception.PhoneAlreadyExistsException;
import com.example.HotelM.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer createCustomer(CustomerDTO dto) {
        if (customerRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new EmailAlreadyExistsException("Email already exists: " + dto.getEmail());
        }
        if (customerRepository.findByPhone(dto.getPhone()).isPresent()) {
            throw new PhoneAlreadyExistsException("Phone already exists: " + dto.getPhone());
        }

        Customer c = new Customer();
        c.setFname(dto.getFname());
        c.setLname(dto.getLname());
        c.setNationality(dto.getNationality());
        c.setPhone(dto.getPhone());
        c.setAddress(dto.getAddress());
        c.setEmail(dto.getEmail());
        c.setNationalId(dto.getNationalId());
        return customerRepository.save(c);
    }


    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Optional<Customer> getCustomerById(int id) {
        return customerRepository.findById(id);
    }

    public Customer updateCustomer(int id, CustomerDTO dto) {
        Optional<Customer> optionalCustomer = customerRepository.findById(id);
        if (optionalCustomer.isEmpty()) return null;

        Customer customer = optionalCustomer.get();

        if (dto.getEmail() != null && !dto.getEmail().equals(customer.getEmail())) {
            customerRepository.findByEmail(dto.getEmail()).ifPresent(existing -> {
                throw new EmailAlreadyExistsException("Email already exists: " + dto.getEmail());
            });
            customer.setEmail(dto.getEmail());
        }

        if (dto.getPhone() != null && !dto.getPhone().equals(customer.getPhone())) {
            customerRepository.findByPhone(dto.getPhone()).ifPresent(existing -> {
                throw new PhoneAlreadyExistsException("Phone already exists: " + dto.getPhone());
            });
            customer.setPhone(dto.getPhone());
        }

        if (dto.getFname() != null) customer.setFname(dto.getFname());
        if (dto.getLname() != null) customer.setLname(dto.getLname());
        if (dto.getNationality() != null) customer.setNationality(dto.getNationality());
        if (dto.getAddress() != null) customer.setAddress(dto.getAddress());
        if (dto.getNationalId() != null) customer.setNationalId(dto.getNationalId());

        return customerRepository.save(customer);
    }



    public void deleteCustomer(int id) {
        customerRepository.deleteById(id);
    }

    public Optional<Customer> getCustomerByNationalId(String nationalId) {
        return customerRepository.findByNationalId(nationalId);
    }



}
