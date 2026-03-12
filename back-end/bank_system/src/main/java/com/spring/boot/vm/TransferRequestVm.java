package com.spring.boot.vm;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class TransferRequestVm {

    @NotEmpty(message = "Recipient.account.number")
    private String recipientAccountNumber;

    @NotNull(message = "Amount.must.not.null")
    @DecimalMin(value = "0.01", message = "Amount.must.greater")
    private Double amount;
}