package com.modart00.barber_system.service;

import com.modart00.barber_system.dto.request.CustomerRequest;
import com.modart00.barber_system.dto.response.CustomerResponse;
import com.modart00.barber_system.entity.Customer;
import com.modart00.barber_system.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    CustomerService(CustomerRepository customerRepository){
        this.customerRepository = customerRepository;
    }

    public CustomerResponse addCustomer(CustomerRequest request) {
        Customer customer = new Customer();
        customer.setName(request.getName());
        customer.setEmail(request.getEmail());
        customer.setPhoneNumber(request.getPhoneNumber());
        Customer savedCustomer = customerRepository.save(customer);

        return new CustomerResponse(savedCustomer.getId(),
                savedCustomer.getName(),
                savedCustomer.getEmail(),savedCustomer.getPhoneNumber());
    }

    public List<CustomerResponse> getAllCustomers() {
        return customerRepository.findAll()
                .stream()
                .map(customer -> new CustomerResponse(customer.getId(),
                customer.getName(),
                customer.getEmail(),
                customer.getPhoneNumber()))
                .toList();
    }

    public CustomerResponse findById(Long id){
        Customer customer = customerRepository.findById(id).orElse(null);

        if (customer == null) return null;

        return new CustomerResponse(customer.getId(),
                customer.getName(),
                customer.getEmail(),
                customer.getPhoneNumber());

    }


    public void deleteById(Long id){
        customerRepository.deleteById(id);
    }

    public CustomerResponse updateCustomer(Long id, CustomerRequest request) {

        Customer customer = customerRepository.findById(id)
                .orElse(null);

        if (customer == null) {
            return null;
        }

        customer.setName(request.getName());
        customer.setEmail(request.getEmail());
        customer.setPhoneNumber(request.getPhoneNumber());

        Customer updatedCustomer = customerRepository.save(customer);

        return new CustomerResponse(
                updatedCustomer.getId(),
                updatedCustomer.getName(),
                updatedCustomer.getEmail(),
                updatedCustomer.getPhoneNumber()
        );
    }

}
