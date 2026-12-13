package com.spartan.Spring_Security.service;

import com.spartan.Spring_Security.dto.RoleRequestDto;
import com.spartan.Spring_Security.dto.RoleResponseDto;
import com.spartan.Spring_Security.entity.Role;
import com.spartan.Spring_Security.repository.RoleRepository;
import org.springframework.stereotype.Service;


@Service
public class RoleService {


    private RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository){

    this.roleRepository=roleRepository;}



    public   RoleResponseDto  addRole(RoleRequestDto roleRequestDto){

        Role role=new Role();
        role.setName(roleRequestDto.getRole());

       roleRepository.save(role);

      RoleResponseDto roleResponseDto=new RoleResponseDto();
        roleResponseDto.setRole(role.getName());
        roleResponseDto.setMessage("Role have been added Successfully");

        return roleResponseDto;


    }


}
