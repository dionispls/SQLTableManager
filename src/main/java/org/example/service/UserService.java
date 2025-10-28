package org.example.service;

import org.example.dto.UserDto;
import org.example.entity.User;
import org.example.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    private final UserRepository repo;
    private final UserMapper mapper;

    public UserService(UserRepository repo, UserMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    public List<UserDto> getAll() {
        List<User> users = repo.findAll();
        List<UserDto> dtos = new ArrayList<>();
        for (User user : users) {
            dtos.add(mapper.toDto(user));
        }
        return dtos;
    }

    public UserDto getById(int id) {
        User user = repo.findById(id).orElse(null);
        if (user == null) {
            return null;
        }
        return mapper.toDto(user);
    }

    public UserDto insert(UserDto dto) {
        User user = repo.save(mapper.toEntity(dto));
        return mapper.toDto(user);
    }

    public boolean isEmpty() {
        return repo.count() == 0;
    }
}
