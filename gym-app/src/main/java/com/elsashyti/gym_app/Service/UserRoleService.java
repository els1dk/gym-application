package com.elsashyti.gym_app.Service;

import com.elsashyti.gym_app.DTO.UsersDto;
import com.elsashyti.gym_app.Entity.Users;
import com.elsashyti.gym_app.Mapper.MapperInterface.UserMapperInterface;
import com.elsashyti.gym_app.Repository.UserRepository;
import com.elsashyti.gym_app.Service.ServiceInterface.UserRoleServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UserRoleService implements UserRoleServiceInterface {
    @Autowired
    private UserMapperInterface mapper;
    @Autowired
    private UserRepository userRepository;
    @Override
    public UsersDto createUser(UsersDto usersDto) {
        Users users=mapper.toEntity(usersDto);
        return mapper.toDto(userRepository.save(users));

    }

    @Override
    public List<UsersDto> getAllUsers(UsersDto usersDto) {
        return userRepository.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    public UsersDto getUsersById(Integer idUsers) {
        return userRepository.findById(idUsers).map(mapper::toDto).orElse(null);
    }

    @Override
    public UsersDto updateUsers(UsersDto usersDto) {
        return mapper.toDto(userRepository.save(mapper.toEntity(usersDto)));
    }

    @Override
    public UsersDto deleteUsers(Integer idUsers) {
        UsersDto deletedObjects=getUsersById(idUsers);
        userRepository.deleteById(idUsers);
        return deletedObjects;
    }
}
