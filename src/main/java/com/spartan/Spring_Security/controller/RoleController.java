package com.spartan.Spring_Security.controller;

import com.spartan.Spring_Security.dto.RoleRequestDto;
import com.spartan.Spring_Security.dto.RoleResponseDto;
import com.spartan.Spring_Security.entity.Role;
import com.spartan.Spring_Security.service.RoleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/roles")
public class RoleController {

private RoleService roleService;

public   RoleController(RoleService roleService){

    this.roleService=roleService;

}





   @PostMapping("/add")
    public ResponseEntity<RoleResponseDto> addRole(@RequestBody RoleRequestDto roleRequestDto){

        RoleResponseDto roleResponseDtoo=roleService.addRole(roleRequestDto);

        return ResponseEntity.ok(roleResponseDtoo);





    }




}
