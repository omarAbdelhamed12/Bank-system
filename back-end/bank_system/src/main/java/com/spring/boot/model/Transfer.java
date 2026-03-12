package com.spring.boot.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Transfer extends BaseEntity{

    @Column(nullable = false)
    private String senderAccountNumber;
    @Column(nullable = false)
    private String recipientAccountNumber;
    @Column(nullable = false)
    private Double amount;
    private LocalDateTime transferDate;
}
