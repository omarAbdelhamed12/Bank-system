package com.spring.boot.controller;

import com.spring.boot.dto.TransferDto;
import com.spring.boot.exception.CustomSystemException;
import com.spring.boot.service.TransferService;
import com.spring.boot.vm.TransferRequestVm;
import com.spring.boot.vm.TransferResponseVm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transfers")
@CrossOrigin(origins = "http://localhost:4200")
@Validated
public class TransferController {
    @Autowired
    private TransferService transferService;

    @PostMapping
    public ResponseEntity<TransferResponseVm> transferFunds(
            @RequestBody TransferRequestVm transferRequestVm) {
        return ResponseEntity.accepted().body(transferService.transferFunds(transferRequestVm));
    }

    @GetMapping("/getAllTransfer")
    public ResponseEntity<List<TransferDto>> getTransfers() {
        try {
            List<TransferDto> transfers = transferService.getTransferDto();
            return ResponseEntity.ok(transfers);
        } catch (CustomSystemException ex) {
            return ResponseEntity.badRequest().build();
        }
    }
}
