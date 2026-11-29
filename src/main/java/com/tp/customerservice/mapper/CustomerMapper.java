package com.tp.customerservice.mapper;

import com.tp.customerservice.dto.CustomerRequestDTO;
import com.tp.customerservice.dto.CustomerResponseDTO;
import com.tp.customerservice.entity.Customer;
import com.tp.customerservice.entity.CustomerStatus;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {

    public CustomerResponseDTO toResponse(Customer customer) {
        return new CustomerResponseDTO(
                customer.getId(),
                customer.getFullName(),
                customer.getDocument(),
                customer.getEmail(),
                customer.getSegment(),
                customer.getCreditScore(),
                customer.getBalance(),
                customer.getStatus()
        );
    }

    public Customer toEntity(CustomerRequestDTO dto) {
        CustomerStatus status = dto.getStatus() != null ? dto.getStatus() : CustomerStatus.ACTIVE;
        return new Customer(
                dto.getFullName(),
                dto.getDocument(),
                dto.getEmail(),
                dto.getSegment(),
                dto.getCreditScore(),
                dto.getBalance(),
                status
        );
    }

    public void copyToEntity(CustomerRequestDTO dto, Customer target) {
        target.setFullName(dto.getFullName());
        target.setDocument(dto.getDocument());
        target.setEmail(dto.getEmail());
        target.setSegment(dto.getSegment());
        target.setCreditScore(dto.getCreditScore());
        target.setBalance(dto.getBalance());
        if (dto.getStatus() != null) {
            target.setStatus(dto.getStatus());
        }
    }
}
