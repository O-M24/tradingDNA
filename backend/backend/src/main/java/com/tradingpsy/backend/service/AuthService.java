package com.tradingpsy.backend.service;

import com.tradingpsy.backend.dto.AuthResponse;
import com.tradingpsy.backend.dto.LoginRequest;
import com.tradingpsy.backend.dto.RegisterRequest;
import com.tradingpsy.backend.model.Role;
import com.tradingpsy.backend.entity.User;
import com.tradingpsy.backend.exception.UserAlreadyExistsException;
import com.tradingpsy.backend.repository.UserRepository;
import com.tradingpsy.backend.security.JwtService;
import com.tradingpsy.backend.service.validator.UserValidator;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Service class for handling authentication operations.
 */
@Service
public class AuthService {

    private static final Logger logger = LoggerFactory.getLogger(AuthService.class);

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final UserValidator userValidator;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService,
            AuthenticationManager authenticationManager, UserValidator userValidator) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
        this.userValidator = userValidator;
    }

    /**
     * Registers a new user.
     *
     * @param request the registration request containing email and password
     * @return an AuthResponse containing the JWT token
     * @throws UserAlreadyExistsException if the email is already in use
     */
    public AuthResponse register(RegisterRequest request) {
        logger.info("Attempting to register user with email: {}", request.getEmail());
        userValidator.validate(request.getEmail(), request.getPassword());
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            logger.warn("Registration failed: User with email {} already exists", request.getEmail());
            throw new UserAlreadyExistsException("User with email " + request.getEmail() + " already exists");
        }
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setDob(request.getDob());
        user.setRole(Role.USER);

        userRepository.save(user);
        logger.info("User registered successfully: {}", request.getEmail());
        var jwtToken = jwtService.generateToken(user);
        return AuthResponse.builder().token(jwtToken).build();
    }

    /**
     * Authenticates a user and returns a JWT token.
     *
     * @param request the login request containing email and password
     * @return an AuthResponse containing the JWT token
     * @throws BadCredentialsException if authentication fails
     */
    public AuthResponse login(LoginRequest request) {
        logger.info("Attempting to login user with email: {}", request.getEmail());
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        } catch (BadCredentialsException e) {
            logger.warn("Login failed: Invalid credentials for email {}", request.getEmail());
            throw new BadCredentialsException("Invalid email or password");
        }
        var user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> {
                    logger.warn("Login failed: User not found for email {}", request.getEmail());
                    return new BadCredentialsException("User not found");
                });
        logger.info("User logged in successfully: {}", request.getEmail());
        var jwtToken = jwtService.generateToken(user);
        return AuthResponse.builder().token(jwtToken).build();
    }
}
