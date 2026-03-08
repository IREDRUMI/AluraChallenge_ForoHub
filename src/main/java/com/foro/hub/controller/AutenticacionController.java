package com.foro.hub.controller;

import com.foro.hub.domain.usuario.DatosAutenticacionUsuario;
import com.foro.hub.domain.usuario.DatosTokenJWT;
import com.foro.hub.domain.usuario.Usuario;
import com.foro.hub.infra.security.TokenService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
@RequiredArgsConstructor
public class AutenticacionController {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    @PostMapping
    public DatosTokenJWT autenticarUsuario(@RequestBody @Valid DatosAutenticacionUsuario datos) {
        var authToken = new UsernamePasswordAuthenticationToken(datos.login(), datos.password());
        var authentication = authenticationManager.authenticate(authToken);
        var tokenJWT = tokenService.generarToken((Usuario) authentication.getPrincipal());
        return new DatosTokenJWT(tokenJWT);
    }
}