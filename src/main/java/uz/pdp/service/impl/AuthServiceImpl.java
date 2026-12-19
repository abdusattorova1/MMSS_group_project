package uz.pdp.service.impl;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.pdp.dto.request.LoginRequest;
import uz.pdp.dto.request.RegisterRequest;
import uz.pdp.dto.response.AuthResponse;
import uz.pdp.entity.RefreshToken;
import uz.pdp.entity.User;
import uz.pdp.enums.RoleName;
import uz.pdp.exception.ForbiddenException;
import uz.pdp.exception.ResourceAlreadyExistsException;
import uz.pdp.mapper.UserMapper;
import uz.pdp.repository.RoleRepository;
import uz.pdp.repository.UserRepository;
import uz.pdp.security.RefreshTokenService;
import uz.pdp.security.jwt.JwtService;
import uz.pdp.service.AuthService;

import java.util.HashSet;
import java.util.Set;

@Service
@Transactional
public class AuthServiceImpl implements AuthService {

    private static final String TOKEN_TYPE = "Bearer";

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;
    private final UserMapper userMapper;

    public AuthServiceImpl(
            UserRepository userRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            JwtService jwtService,
            RefreshTokenService refreshTokenService,
            UserMapper userMapper) {

        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.refreshTokenService = refreshTokenService;
        this.userMapper = userMapper;
    }

    @Override
    public AuthResponse register(RegisterRequest request) {

        String username = request.getUsername().trim();
        if (userRepository.existsByUsername(username)) {
            throw new ResourceAlreadyExistsException("Username is already taken");
        }

        var role = roleRepository.findByName(RoleName.STUDENT)
                .orElseThrow(() ->
                        new IllegalStateException("Default STUDENT role is missing"));

        User user = User.builder()
                .fullName(request.getFullName().trim())
                .username(username)
                .password(passwordEncoder.encode(request.getPassword()))
                .phoneNumber(request.getPhoneNumber().trim())
                .roles(new HashSet<>(Set.of(role)))
                .enabled(true)
                .build();

        userRepository.save(user);

        return buildAuthResponse(user);
    }

    @Override
    public AuthResponse login(LoginRequest request) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername().trim(),
                        request.getPassword()
                )
        );

        User user = (User) authentication.getPrincipal();

        return buildAuthResponse(user);
    }

    /** Refresh token bir martalik: ishlatilganda yangisi beriladi (rotation). */
    @Override
    public AuthResponse refreshToken(String refreshToken) {

        RefreshToken stored = refreshTokenService.findByToken(refreshToken);
        refreshTokenService.verifyExpiration(stored);

        User user = stored.getUser();
        if (!user.isEnabled()) {
            throw new ForbiddenException("Account is disabled");
        }

        refreshTokenService.deleteToken(refreshToken);

        return buildAuthResponse(user);
    }

    @Override
    public void logout(String refreshToken) {
        refreshTokenService.deleteToken(refreshToken);
    }

    private AuthResponse buildAuthResponse(User user) {
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(user);

        return AuthResponse.builder()
                .accessToken(jwtService.generateToken(user))
                .refreshToken(refreshToken.getToken())
                .tokenType(TOKEN_TYPE)
                .expiresIn(jwtService.getExpirationMillis())
                .user(userMapper.toResponse(user))
                .build();
    }
}
