package com.example.smallAmazon.controller;

import com.example.smallAmazon.dto.RoleDto;
import com.example.smallAmazon.dto.UserRequestDto;
import com.example.smallAmazon.dto.UserResponseDto;
import com.example.smallAmazon.dto.UserResponseProjection;
import com.example.smallAmazon.model.Role;
import com.example.smallAmazon.model.Users;
import com.example.smallAmazon.service.RoleService;
import com.example.smallAmazon.service.TestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("smallAmazon")
public class TestController {
    @Autowired
    private TestService testService;

    @Autowired
    private RoleService roleService;

    @PostMapping("test")
    public String addUser(@RequestBody UserRequestDto userRequestDto){
        return testService.addUser(userRequestDto);
    }

    @PutMapping("test")
    public String updateUser(@RequestBody UserRequestDto userRequestDto){
        return testService.updateUser(userRequestDto);
    }

    @GetMapping("get/{id}")
    public UserResponseProjection getUserById(@PathVariable String id){
        return  testService.getById(id);
    }

    @GetMapping("get/all")
    public List<UserResponseDto> getUsers(){
        return  testService.getAll();
    }


    @DeleteMapping("delete/{id}")
    public String deleteUserById(@PathVariable String id){
        return  testService.deleteById(id);
    }

    @PostMapping("role")
    public String addRole(@RequestBody RoleDto roleDto){
        return roleService.addRole(roleDto);

    }
    @DeleteMapping("role/{id}")
    public String deleteRole(@PathVariable String id){
        return roleService.deleteRoleById(id);
    }
    @GetMapping("role/{id}")
    public Role getRoleById(@PathVariable String id){
        return roleService.getRoleById(id);
    }
    @PutMapping("role")
    public String updateRole(@RequestBody RoleDto roleDto){
        return roleService.updateRole(roleDto);
    }

}
