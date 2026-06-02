package com.modart00.barber_system.service;

import com.modart00.barber_system.dto.request.AppointmentRequest;
import com.modart00.barber_system.dto.response.AppointmentResponse;
import com.modart00.barber_system.entity.Appointment;
import com.modart00.barber_system.entity.Customer;
import com.modart00.barber_system.entity.Employee;
import com.modart00.barber_system.entity.Operation;
import com.modart00.barber_system.repository.AppointmentRepository;
import com.modart00.barber_system.repository.CustomerRepository;
import com.modart00.barber_system.repository.EmployeeRepository;
import com.modart00.barber_system.repository.OperationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final CustomerRepository customerRepository;
    private final EmployeeRepository employeeRepository;
    private final OperationRepository operationRepository;

    public AppointmentService(AppointmentRepository appointmentRepository,
                              CustomerRepository customerRepository,
                              EmployeeRepository employeeRepository,
                              OperationRepository operationRepository) {
        this.appointmentRepository = appointmentRepository;
        this.customerRepository = customerRepository;
        this.employeeRepository = employeeRepository;
        this.operationRepository = operationRepository;
    }

    public AppointmentResponse addAppointment(AppointmentRequest request) {

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElse(null);

        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElse(null);

        Operation operation = operationRepository.findById(request.getOperationId())
                .orElse(null);

        if (customer == null || employee == null || operation == null) {
            return null;
        }

        Appointment appointment = new Appointment();

        appointment.setDate(request.getDate());
        appointment.setDetail(request.getDetail());
        appointment.setCustomer(customer);
        appointment.setEmployee(employee);
        appointment.setOperation(operation);

        Appointment savedAppointment = appointmentRepository.save(appointment);

        return toResponse(savedAppointment);
    }

    public List<AppointmentResponse> getAllAppointments() {
        return appointmentRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public AppointmentResponse findById(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElse(null);

        if (appointment == null) {
            return null;
        }

        return toResponse(appointment);
    }

    public AppointmentResponse updateAppointment(Long id, AppointmentRequest request) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElse(null);

        if (appointment == null) {
            return null;
        }

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElse(null);

        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElse(null);

        Operation operation = operationRepository.findById(request.getOperationId())
                .orElse(null);

        if (customer == null || employee == null || operation == null) {
            return null;
        }

        appointment.setDate(request.getDate());
        appointment.setDetail(request.getDetail());
        appointment.setCustomer(customer);
        appointment.setEmployee(employee);
        appointment.setOperation(operation);

        Appointment updatedAppointment = appointmentRepository.save(appointment);

        return toResponse(updatedAppointment);
    }

    public void deleteById(Long id) {
        appointmentRepository.deleteById(id);
    }

    private AppointmentResponse toResponse(Appointment appointment) {
        return new AppointmentResponse(
                appointment.getId(),
                appointment.getDate(),
                appointment.getDetail(),

                appointment.getCustomer().getId(),
                appointment.getCustomer().getName(),

                appointment.getEmployee().getId(),
                appointment.getEmployee().getName(),

                appointment.getOperation().getId(),
                appointment.getOperation().getName(),
                appointment.getOperation().getCost()
        );
    }
}