package com.spring.boot.service;

import com.spring.boot.dto.TransferDto;
import com.spring.boot.vm.TransferRequestVm;
import com.spring.boot.vm.TransferResponseVm;

import java.util.List;

public interface TransferService {
    TransferResponseVm transferFunds(TransferRequestVm  transferRequestVm);
    List<TransferDto> getTransferDto();

}
