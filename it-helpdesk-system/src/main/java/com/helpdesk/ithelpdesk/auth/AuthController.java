
package com.helpdesk.ithelpdesk.auth;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AppUser user) {

        AppUser savedUser = authService.register(user);

        return ResponseEntity.status(HttpStatus.CREATED).body(
            new RegisterResponse(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail()
            )
        );
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
          @RequestBody LoginRequest request) {

          LoginResponse response = authService.login(request);

          return ResponseEntity.ok(response);
     }


    public record RegisterResponse(Long id, String name, String email) {
    }
}
