package com.forohub.service;

import com.forohub.dto.AuthDto;
import com.forohub.dto.TokenDto;
import com.forohub.entity.Usuario;
import com.forohub.repository.UsuarioRepository;
import com.forohub.security.TokenService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;
    private final UsuarioRepository usuarioRepository;

    public AuthService(AuthenticationManager authenticationManager, TokenService tokenService, UsuarioRepository usuarioRepository) {
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
        this.usuarioRepository = usuarioRepository;
    }

    public TokenDto autenticarUsuario(AuthDto authDto) {
        Authentication authToken = new UsernamePasswordAuthenticationToken(
                authDto.email(),
                authDto.contrasena()
        );

        var usuarioAutenticado = authenticationManager.authenticate(authToken);
        var JWTtoken = tokenService.generarToken((Usuario) usuarioAutenticado.getPrincipal());

        return new TokenDto(JWTtoken);
    }
}