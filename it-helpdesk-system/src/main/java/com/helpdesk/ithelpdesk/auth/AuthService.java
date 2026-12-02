
package com.helpdesk.ithelpdesk.auth;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
	
	
	private final JwtService jwtService;
    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;
    

    public AuthService(
            AppUserRepository appUserRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public AppUser register(AppUser user) {

        if (appUserRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("Email is already registered");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return appUserRepository.save(user);
    }
    

    public LoginResponse login(LoginRequest request) {
    	AppUser user = appUserRepository
    			.findByEmail(request.getEmail())
                .orElseThrow(() ->
                new RuntimeException("Invalid email or password"));

        if (!passwordEncoder.matches(
               request.getPassword(), user.getPassword())) {
               throw new RuntimeException("Invalid email or password");
        }

        String token = jwtService.generateToken(user.getEmail());

        return new LoginResponse(
              token,
              user.getId(),
              user.getName(),
              user.getEmail()
        );
    }

}
