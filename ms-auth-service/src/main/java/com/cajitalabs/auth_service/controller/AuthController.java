package com.cajitalabs.auth_service.controller;

import com.cajitalabs.auth_service.dto.UserRequestDTO;
import com.cajitalabs.auth_service.dto.UserResponseDTO;
import com.cajitalabs.auth_service.service.UserService;
import com.cajitalabs.auth_service.dto.AuthRequestDTO;
import com.cajitalabs.auth_service.dto.AuthResponseDTO;
import com.cajitalabs.auth_service.entity.User;
import com.cajitalabs.auth_service.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final JwtUtil jwtUtil;
    private final UserService userService;
    private final PasswordEncoder pswEncoder;
    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody AuthRequestDTO request) {
        User user=userService.findByUsername(request.getUsername());
        // 🔥 aquí luego validaremos contra DB
        if ( !pswEncoder.matches(request.getPassword(),user.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        String token = jwtUtil.generateToken(user);
        return ResponseEntity.ok(new AuthResponseDTO(token));

    }
    //deprecated, borrar cuando sea necesario, solo util para pruebas
    @GetMapping("/orders")
    public String listOrders() {


        if (pswEncoder.matches(("1234"),"$2a$10$5P4VVO/NvhIED283hDKQ5OgrBHnQolgpcIfSnEEIQR1zqb44sl3Z.")){
            return "ok";
        }
        return "does not match";
    }
    @PostMapping("/create")
    public ResponseEntity<UserResponseDTO> createUser(@RequestBody UserRequestDTO request) {
        {
            UserResponseDTO responseDTO=userService.createUser(request);
            return ResponseEntity.ok(responseDTO);
        }
    }
}
