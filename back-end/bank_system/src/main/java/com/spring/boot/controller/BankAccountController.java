package com.spring.boot.controller;

import com.spring.boot.dto.BankAccountDto;
import com.spring.boot.service.BankAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/BankAccount")
@CrossOrigin(origins = "http://localhost:4200")
@Validated
public class BankAccountController {

    @Autowired
    private BankAccountService bankAccountService;

    @GetMapping("/getAccount")
    public ResponseEntity<BankAccountDto> getAccount(){
        return ResponseEntity.ok(bankAccountService.getBankAccountDto());
    }
}
