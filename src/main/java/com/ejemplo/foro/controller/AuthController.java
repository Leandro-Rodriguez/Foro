package com.ejemplo.foro.controller;

import com.ejemplo.foro.security.JwtService;  // <- este es el import clave
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtService jwtService;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping
    public ResponseEntity<AuthResponse> autenticar(@RequestBody AuthRequest request) {
        boolean valido = validarUsuario(request.getEmail(), request.getPassword());
        if (!valido) {
            return ResponseEntity.status(401).build();
        }

        String token = jwtService.generarToken(request.getEmail());
        return ResponseEntity.ok(new AuthResponse(token));
    }

    private boolean validarUsuario(String email, String password) {
        return email.equals("usuario@foro.com") && password.equals("1234");
    }
}

// Clases auxiliares
class AuthRequest {
    private String email;
    private String password;
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}

class AuthResponse {
    private String token;
    public AuthResponse(String token) { this.token = token; }
    public String getToken() { return token; }
}