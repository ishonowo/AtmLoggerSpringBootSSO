package com.infinity.app.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.infinity.app.dto.LdapUserDto;
import com.infinity.app.service.LdapUserService;

@RestController
@RequestMapping("/atm/database/api/ldap-users")
public class LdapUserController {

    private final LdapUserService ldapUserService;

    public LdapUserController(LdapUserService ldapUserService) {
        this.ldapUserService = ldapUserService;
    }

    @GetMapping
    public ResponseEntity<List<LdapUserDto>> search(
            @RequestParam(required = false) String q) {
        return ResponseEntity.ok(ldapUserService.findContacts(q));
    }
}