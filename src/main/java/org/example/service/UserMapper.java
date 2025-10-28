package org.example.service;

import org.example.dto.UserDto;
import org.example.entity.User;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    private final ModelMapper mapper = new ModelMapper();

    public UserDto toDto(User user) {
        return mapper.map(user, UserDto.class);
    }

    public User toEntity(UserDto dto) {
        return mapper.map(dto, User.class);
    }
}
