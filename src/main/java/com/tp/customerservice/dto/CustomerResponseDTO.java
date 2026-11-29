package com.tp.customerservice.dto;

import com.tp.customerservice.entity.CustomerSegment;
import com.tp.customerservice.entity.CustomerStatus;

public class CustomerResponseDTO {

    private Long id;
    private String fullName;
    private String document;
    private String email;
    private CustomerSegment segment;
    private Integer creditScore;
    private CustomerStatus status;

    public CustomerResponseDTO() {
    }

    public CustomerResponseDTO(Long id, String fullName, String document, String email,
                               CustomerSegment segment, Integer creditScore, CustomerStatus status) {
        this.id = id;
        this.fullName = fullName;
        this.document = document;
        this.email = email;
        this.segment = segment;
        this.creditScore = creditScore;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public CustomerSegment getSegment() {
        return segment;
    }

    public void setSegment(CustomerSegment segment) {
        this.segment = segment;
    }

    public Integer getCreditScore() {
        return creditScore;
    }

    public void setCreditScore(Integer creditScore) {
        this.creditScore = creditScore;
    }

    public CustomerStatus getStatus() {
        return status;
    }

    public void setStatus(CustomerStatus status) {
        this.status = status;
    }
}
