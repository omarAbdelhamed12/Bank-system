package com.spring.boot.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class TransferDto {

    private String senderAccountNumber;

    private String recipientAccountNumber;

    private Double amount;

    private LocalDateTime transferDate;
}
