package com.spring.boot.service.impl;

import com.spring.boot.dto.TransferDto;
import com.spring.boot.dto.UserDto;
import com.spring.boot.exception.CustomSystemException;
import com.spring.boot.model.BankAccount;
import com.spring.boot.model.Transfer;
import com.spring.boot.model.User;
import com.spring.boot.modelMapper.TransferMapper;
import com.spring.boot.repo.BankAccountRepo;
import com.spring.boot.repo.TransferRepo;
import com.spring.boot.repo.UserRepo;
import com.spring.boot.service.TransferService;
import com.spring.boot.vm.TransferRequestVm;
import com.spring.boot.vm.TransferResponseVm;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransferServiceImpl implements TransferService {

    @Autowired
    private TransferRepo transferRepo;

    @Autowired
    private BankAccountRepo bankAccountRepo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private TransferMapper transferMapper;

    @Override
    @Transactional
    public TransferResponseVm transferFunds(TransferRequestVm transferRequestVm) {

        // احصل على Authentication من SecurityContext
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new CustomSystemException("User.not.authenticated");
        }

        // احصل على UserDto من الـ Principal
        UserDto userDto = (UserDto) authentication.getPrincipal();

        // جلب الـ User entity من DB
        User user = userRepo.findByUserName(userDto.getUserName())
                .orElseThrow(() -> new CustomSystemException("User.not.found"));

        // جلب حساب المرسل
        BankAccount senderAccount = user.getBankAccount();
        if (senderAccount == null) {
            throw new CustomSystemException("Sender account not found");
        }

        // جلب حساب المستلم
        BankAccount recipientAccount = bankAccountRepo
                .findByAccountNumber(transferRequestVm.getRecipientAccountNumber())
                .orElseThrow(() -> new CustomSystemException("Recipient account not found"));

        Double amount = transferRequestVm.getAmount();

        if (amount <= 0) {
            throw new CustomSystemException("Amount must be positive");
        }

        if (senderAccount.getBalance() < amount) {
            throw new CustomSystemException("Insufficient funds");
        }

        // تحديث الأرصدة
        senderAccount.setBalance((float) (senderAccount.getBalance() - amount));
        recipientAccount.setBalance((float) (recipientAccount.getBalance() + amount));

        bankAccountRepo.save(senderAccount);
        bankAccountRepo.save(recipientAccount);

        // إنشاء السجل في الـ Transfer
        Transfer transfer = transferMapper.toEntity(
                senderAccount.getAccountNumber(),
                recipientAccount.getAccountNumber(),
                amount
        );
        transferRepo.save(transfer);

        // تجهيز الرد
        TransferResponseVm response = new TransferResponseVm();
        response.setSenderAccount(senderAccount.getAccountNumber());
        response.setRecipientAccount(recipientAccount.getAccountNumber());
        response.setAmount(amount);
        response.setMessage("Transfer successful");

        return response;
    }

    @Override
    public List<TransferDto> getTransferDto() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            throw new CustomSystemException("User.not.authenticated");
        }

        UserDto userDto = (UserDto) authentication.getPrincipal();

        User user = userRepo.findByUserName(userDto.getUserName())
                .orElseThrow(() -> new CustomSystemException("User.not.found"));

        BankAccount account = user.getBankAccount();
        if (account == null) {
            throw new CustomSystemException("Bank.account.not.found");
        }

        List<Transfer> transfers = transferRepo.findAllBySenderAccountNumber(account.getAccountNumber());

        // 🔹 استخدام الـ Mapper بدل إنشاء DTO يدوي
        return transferMapper.toDtoList(transfers);
    }
}