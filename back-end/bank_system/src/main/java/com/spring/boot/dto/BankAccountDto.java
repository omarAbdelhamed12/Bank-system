package com.spring.boot.dto;

import com.spring.boot.model.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class BankAccountDto {

    private String accountNumber ;
    private Float balance ;
    private String userName;

}
