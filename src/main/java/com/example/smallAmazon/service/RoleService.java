package com.example.smallAmazon.service;

import com.example.smallAmazon.dto.RoleDto;
import com.example.smallAmazon.model.Role;
import org.springframework.stereotype.Service;


public interface RoleService {
    String addRole(RoleDto roleDto);
    String deleteRoleById(String id);
    Role getRoleById(String id);
    String updateRole(RoleDto roleDto);

}
