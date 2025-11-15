package com.example.smallAmazon.service;

import com.example.smallAmazon.dto.RoleDto;
import com.example.smallAmazon.model.Role;
import com.example.smallAmazon.repository.RoleRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RoleServiceImpl implements RoleService{
    @Autowired
    private RoleRepo roleRepo;


    @Override
    public String addRole(RoleDto roleDto) {
        Role role = new Role();
        role.setRoleDescription(roleDto.getRoleDescription() );
        role.setRoleName(roleDto.getRoleName());
        role.setSalary(roleDto.getSalary());
        roleRepo.save(role);
        return "Role added successfully";
    }

    @Override
    public String deleteRoleById(String id) {
        Optional <Role> roles = roleRepo.findById(id);
        if (roles.isPresent()){
            Role role = roles.get();
            roleRepo.delete(role);
            return "Deleted succesuffully";
        }

        return " The role doesn't exist";
    }

    @Override
    public Role getRoleById(String id) {
        Optional <Role> roles = roleRepo.findById(id);
        if (roles.isPresent()){
            Role role = roles.get();
            return role;
        }
        return null;
    }

    @Override
    public String updateRole(RoleDto roleDto) {
        Optional <Role> roles = roleRepo.findById(roleDto.getId());
        if (roles.isPresent()) {
            Role role = roles.get();
            role.setRoleName(roleDto.getRoleName());
            role.setRoleDescription(roleDto.getRoleDescription());
            role.setSalary(roleDto.getSalary());
            roleRepo.save(role);
            return "Role updated successfully";

        }
        return "role doesn't exist";
    }

}
