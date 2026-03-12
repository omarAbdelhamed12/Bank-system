package com.spring.boot.vm;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class TransferResponseVm {

    private String senderAccount;

    private String recipientAccount;

    private Double amount;

    private String message;
}
