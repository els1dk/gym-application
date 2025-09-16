package com.elsashyti.gym_app.Service.ServiceInterface;

import com.elsashyti.gym_app.DTO.UsersDto;

import java.util.List;

public interface UserRoleServiceInterface {
    UsersDto createUser(UsersDto usersDto);
    List<UsersDto> getAllUsers(UsersDto usersDto);
    UsersDto getUsersById(Integer idUsers);
    UsersDto updateUsers(UsersDto usersDto);
    UsersDto deleteUsers(Integer idUsers);

}
