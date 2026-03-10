package com.spring.boot.modelMapper;

import com.spring.boot.dto.RoleDto;
import com.spring.boot.dto.UserDto;
import com.spring.boot.model.User;
import com.spring.boot.vm.UserResponseVm;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.stream.Collectors;

@Mapper
public interface UserMapper {
    UserMapper USER_MAPPER = Mappers.getMapper(UserMapper.class);
    @Mapping(source = "userDetails", target = "userDetails")
    @Mapping(source = "roles",target = "roles")
    UserDto toUserDto(User user);
    @Mapping(source = "userDetails", target = "userDetails")
    User toUser(UserDto userDto);
    List<User> toUserList(List<UserDto> userDtos);
    List<UserDto> toUserDtoList(List<User> users);

    UserResponseVm toUserResponseVm(UserDto userDto);
    // من RoleDto → String
    default String mapRoleDtoToString(RoleDto roleDto) {
        if (roleDto == null) return null;
        return roleDto.getCode(); // غيّر getName() لو اسم الخاصية مختلف
    }

    // من List<RoleDto> → List<String>
    default List<String> mapRoleDtoListToStringList(List<RoleDto> roles) {
        if (roles == null) return null;
        return roles.stream()
                .map(this::mapRoleDtoToString)
                .collect(Collectors.toList());
    }
}
