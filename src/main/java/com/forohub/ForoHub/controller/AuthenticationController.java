package com.forohub.ForoHub.controller;

import com.forohub.ForoHub.DTO.DatosAutenticacionUsuario;
import com.forohub.ForoHub.model.Usuario;
import com.forohub.ForoHub.service.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class AuthenticationController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;

    @PostMapping
    public String autenticarUsuario(@RequestBody @Valid DatosAutenticacionUsuario datos) {
        Authentication authToken = new UsernamePasswordAuthenticationToken(datos.login(), datos.password());
        var usuarioAutenticado = (Usuario) authenticationManager.authenticate(authToken).getPrincipal();
        return tokenService.generarToken(usuarioAutenticado);
    }
}