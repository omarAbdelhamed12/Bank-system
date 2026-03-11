package com.spring.boot.service.impl;

import com.spring.boot.dto.BankAccountDto;
import com.spring.boot.dto.UserDto;
import com.spring.boot.exception.CustomSystemException;
import com.spring.boot.model.BankAccount;
import com.spring.boot.model.User;
import com.spring.boot.modelMapper.BankAccountMapper;
import com.spring.boot.repo.BankAccountRepo;
import com.spring.boot.repo.UserRepo;
import com.spring.boot.service.BankAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class BankAccountServiceImpl  implements BankAccountService {
    @Autowired
    private BankAccountRepo bankAccountRepo;

    @Autowired
    private UserRepo userRepo;

    @Override
    public BankAccountDto getBankAccountDto() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            throw new CustomSystemException("User.not.authenticated");
        }

        // احصل على الـ Principal كـ UserDto
        UserDto userDto = (UserDto) authentication.getPrincipal();

        // جلب الـ User entity من DB
        User user = userRepo.findByUserName(userDto.getUserName())
                .orElseThrow(() -> new CustomSystemException("User.not.found"));

        BankAccount account = user.getBankAccount();
        if (account == null) {
            throw new CustomSystemException("Bank.account.not.found");
        }

        return BankAccountMapper.BANK_ACCOUNT_MAPPER.toBankAccountDto(account);
    }
}
