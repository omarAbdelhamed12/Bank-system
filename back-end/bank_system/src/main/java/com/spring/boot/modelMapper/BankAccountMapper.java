package com.spring.boot.modelMapper;

import com.spring.boot.dto.BankAccountDto;
import com.spring.boot.model.BankAccount;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface BankAccountMapper {
    BankAccountMapper BANK_ACCOUNT_MAPPER = Mappers.getMapper(BankAccountMapper.class);
    @Mapping(source = "user.userName", target = "userName")
    BankAccountDto toBankAccountDto(BankAccount bankAccount);
     BankAccount toBankAccount(BankAccountDto bankAccountDto);
}
