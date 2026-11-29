package com.tp.customerservice.service;

import com.tp.customerservice.client.ProductClient;
import com.tp.customerservice.dto.CustomerRequestDTO;
import com.tp.customerservice.dto.CustomerResponseDTO;
import com.tp.customerservice.dto.ProductDTO;
import com.tp.customerservice.entity.Customer;
import com.tp.customerservice.exception.CustomerNotFoundException;
import com.tp.customerservice.mapper.CustomerMapper;
import com.tp.customerservice.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerService {

    private final CustomerRepository repository;
    private final CustomerMapper mapper;
    private final ProductClient productClient;

    public CustomerService(CustomerRepository repository, CustomerMapper mapper, ProductClient productClient) {
        this.repository = repository;
        this.mapper = mapper;
        this.productClient = productClient;
    }

    public List<CustomerResponseDTO> findAll() {
        return repository.findByDeletedFalse().stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    public CustomerResponseDTO findById(Long id) {
        return mapper.toResponse(getOrThrow(id));
    }

    public List<ProductDTO> findProductsByCustomer(Long id) {
        getOrThrow(id);
        return productClient.findByCustomer(id);
    }

    public CustomerResponseDTO create(CustomerRequestDTO dto) {
        validar(dto);
        if (repository.existsByDocument(dto.getDocument())) {
            throw new IllegalArgumentException("Ya existe un cliente con el documento " + dto.getDocument());
        }
        Customer saved = repository.save(mapper.toEntity(dto));
        return mapper.toResponse(saved);
    }

    public CustomerResponseDTO update(Long id, CustomerRequestDTO dto) {
        validar(dto);
        Customer existing = getOrThrow(id);
        if (!existing.getDocument().equals(dto.getDocument())
                && repository.existsByDocument(dto.getDocument())) {
            throw new IllegalArgumentException("Ya existe un cliente con el documento " + dto.getDocument());
        }
        mapper.copyToEntity(dto, existing);
        return mapper.toResponse(repository.save(existing));
    }

    public void delete(Long id) {
        Customer existing = getOrThrow(id);
        existing.setDeleted(true);
        repository.save(existing);
    }

    private void validar(CustomerRequestDTO dto) {
        if (dto == null) {
            throw new IllegalArgumentException("El cuerpo de la peticion es obligatorio");
        }
        if (dto.getFullName() == null || dto.getFullName().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre completo es obligatorio");
        }
        if (dto.getDocument() == null || dto.getDocument().trim().isEmpty()) {
            throw new IllegalArgumentException("El documento es obligatorio");
        }
        if (dto.getEmail() == null || dto.getEmail().trim().isEmpty() || !dto.getEmail().contains("@")) {
            throw new IllegalArgumentException("El email es obligatorio y debe ser valido");
        }
        if (dto.getSegment() == null) {
            throw new IllegalArgumentException("El segmento es obligatorio (RETAIL, PREMIUM, BUSINESS)");
        }
        if (dto.getCreditScore() == null || dto.getCreditScore() < 0 || dto.getCreditScore() > 1000) {
            throw new IllegalArgumentException("El credit score es obligatorio y debe estar entre 0 y 1000");
        }
        if (dto.getBalance() == null) {
            throw new IllegalArgumentException("El saldo es obligatorio");
        }
        if (dto.getBalance().signum() < 0) {
            throw new IllegalArgumentException("El saldo no puede ser negativo");
        }
    }

    private Customer getOrThrow(Long id) {
        return repository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));
    }
}
