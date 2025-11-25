package com.elsashyti.gym_app.Controller;

import com.elsashyti.gym_app.DTO.UsersDto;
import com.elsashyti.gym_app.Service.ServiceInterface.UserRoleServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/gymapp/users")
public class UsersController {
    @Autowired
    private UserRoleServiceInterface userRoleServiceInterface;
    @GetMapping
    public List<UsersDto> getAllUsers(UsersDto usersDto){
        return userRoleServiceInterface.getAllUsers(usersDto);
    }
    @GetMapping("/getUsersById/{id}")
    public UsersDto getUsersById(@PathVariable("id")Integer idUsers){
        return userRoleServiceInterface.getUsersById(idUsers);
    }
    @PostMapping("/createUsers")
    public UsersDto createUsers(@Validated @RequestBody UsersDto usersDto){
        return userRoleServiceInterface.createUser(usersDto);
    }
    @PatchMapping("/updateUsers/{id}")
    public  UsersDto updateUsers(@PathVariable("id") @RequestBody UsersDto usersDto)
    {
        return userRoleServiceInterface.updateUsers(usersDto);
    }
    @DeleteMapping("/deleteUsers/{id}")
    public UsersDto deleteUsers(@PathVariable("id")Integer idUsers)
    {
        return userRoleServiceInterface.deleteUsers(idUsers);
    }



}
