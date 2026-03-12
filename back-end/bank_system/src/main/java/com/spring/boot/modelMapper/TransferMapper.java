package com.spring.boot.modelMapper;

import com.spring.boot.dto.TransferDto;
import com.spring.boot.model.Transfer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

// 🔹 أهم سطر
import java.time.LocalDateTime;
import java.util.List;

@Mapper(componentModel = "spring")
public interface TransferMapper {

    @Mapping(target = "senderAccountNumber", source = "senderAccount")
    @Mapping(target = "recipientAccountNumber", source = "recipientAccount")
     Transfer toEntity(String senderAccount, String recipientAccount, Double amount);

    @Mapping(target = "senderAccountNumber", source = "senderAccountNumber")
    @Mapping(target = "recipientAccountNumber", source = "recipientAccountNumber")
    @Mapping(target = "amount", source = "amount")
    @Mapping(target = "transferDate", source = "transferDate")
    TransferDto toDto(Transfer transfer);


    List<TransferDto> toDtoList(List<Transfer> transfers);

}