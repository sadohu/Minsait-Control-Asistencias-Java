package com.minsait.asistencia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.minsait.asistencia.dto.LoginRequestDto;
import com.minsait.asistencia.dto.LoginResponseDto;
import com.minsait.asistencia.exception.BadRequestException;
import com.minsait.asistencia.security.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    private JwtUtil jwtUtil;

    public AuthController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;

    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto request) {
        try {
            Authentication auth = this.authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

            List<String> roles = auth.getAuthorities().stream()
                    .map(r -> r.getAuthority())
                    .toList();

            String token = jwtUtil.generateToken(request.getUsername(), roles);

            return ResponseEntity.ok(LoginResponseDto.builder()
                    .token(token)
                    .build());

        } catch (Exception e) {
            System.err.println(e.getMessage());
            throw new BadRequestException("Credenciales inválidas");
        }
    }

}
