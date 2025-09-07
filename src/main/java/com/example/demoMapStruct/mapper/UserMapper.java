package com.example.demoMapStruct.mapper;

import com.example.demoMapStruct.dto.UserDTO;
import com.example.demoMapStruct.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDTO toDTO(User user);
    User toEntity(UserDTO userDTO);
}
