package yoot.myapi1.controller;

import jakarta.validation.Valid;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import yoot.myapi1.dto.request.LoginRequest;
import yoot.myapi1.dto.request.RegisterRequest;
import yoot.myapi1.dto.response.ApiResponse;
import yoot.myapi1.dto.response.AuthResponse;
import yoot.myapi1.dto.response.UserProfileResponse;
import yoot.myapi1.exception.ResourceNotFoundException;
import yoot.myapi1.service.UserService;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UserService authService;

    public AuthController(UserService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(
            @Valid @RequestBody RegisterRequest request) {
        try {
            authService.register(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse("Đăng ký thành công"));
        } catch (BadRequestException ex) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @GetMapping("/me")
    public ResponseEntity<UserProfileResponse> me() {
        try {
            return ResponseEntity.ok(authService.me());
        } catch (ResourceNotFoundException ex) {
            return ResponseEntity.notFound().build();
        }
    }

}
