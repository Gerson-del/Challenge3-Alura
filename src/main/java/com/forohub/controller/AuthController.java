package com.forohub.controller;

import com.forohub.dto.AuthDto;
import com.forohub.dto.TokenDto;
import com.forohub.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<TokenDto> autenticarUsuario(@RequestBody @Valid AuthDto authDto) {
        var token = authService.autenticarUsuario(authDto);
        return ResponseEntity.ok(token);
    }
}