package com.modart00.barber_system.controller;

import com.modart00.barber_system.dto.request.CustomerRequest;
import com.modart00.barber_system.dto.response.CustomerResponse;
import com.modart00.barber_system.entity.Customer;
import com.modart00.barber_system.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    public CustomerResponse addCustomer(@Valid @RequestBody CustomerRequest request){
        return customerService.addCustomer(request);
    }

    @GetMapping
    public List<CustomerResponse> getAllCustomers(){
       return  customerService.getAllCustomers();
    }

    @GetMapping("/{id}")
    public CustomerResponse findById(@PathVariable Long id){
        return customerService.findById(id);
    }

    @PutMapping("/{id}")
    public CustomerResponse updateCustomer(@PathVariable Long id,
                                           @Valid @RequestBody CustomerRequest request){
        return customerService.updateCustomer(id,request);
    }

    @DeleteMapping("/{id}")
    public void deleteCustomer(@PathVariable Long id){
        customerService.deleteById(id);
    }


}
