package com.tp.customerservice.controller;

import com.tp.customerservice.dto.CustomerRequestDTO;
import com.tp.customerservice.dto.CustomerResponseDTO;
import com.tp.customerservice.dto.ProductDTO;
import com.tp.customerservice.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/customers")
@Tag(name = "Clientes", description = "Clientes fintech y sus datos")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @Operation(summary = "Lista todos los clientes")
    @ApiResponse(responseCode = "200", description = "Lista de clientes (puede venir vacia)")
    @GetMapping
    public List<CustomerResponseDTO> findAll() {
        return service.findAll();
    }

    @Operation(summary = "Busca un cliente por id")
    @ApiResponse(responseCode = "200", description = "El cliente")
    @ApiResponse(responseCode = "404", description = "No existe un cliente con ese id")
    @GetMapping("/{id}")
    public CustomerResponseDTO findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @Operation(summary = "Lista los productos de un cliente (agregacion via Feign)")
    @ApiResponse(responseCode = "200", description = "Productos del cliente (puede venir vacio)")
    @ApiResponse(responseCode = "404", description = "No existe un cliente con ese id")
    @GetMapping("/{id}/products")
    public List<ProductDTO> findProducts(@PathVariable Long id) {
        return service.findProductsByCustomer(id);
    }

    @Operation(summary = "Crea un cliente")
    @ApiResponse(responseCode = "201", description = "Cliente creado")
    @ApiResponse(responseCode = "400", description = "Datos invalidos o documento duplicado")
    @PostMapping
    public ResponseEntity<CustomerResponseDTO> create(@RequestBody CustomerRequestDTO dto) {
        CustomerResponseDTO created = service.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @Operation(summary = "Actualiza un cliente")
    @ApiResponse(responseCode = "200", description = "Cliente actualizado")
    @ApiResponse(responseCode = "400", description = "Datos invalidos o documento duplicado")
    @ApiResponse(responseCode = "404", description = "No existe un cliente con ese id")
    @PutMapping("/{id}")
    public CustomerResponseDTO update(@PathVariable Long id, @RequestBody CustomerRequestDTO dto) {
        return service.update(id, dto);
    }

    @Operation(summary = "Elimina un cliente (borrado logico)")
    @ApiResponse(responseCode = "204", description = "Cliente marcado como eliminado")
    @ApiResponse(responseCode = "404", description = "No existe un cliente con ese id")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
