package uz.pdp.security;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.pdp.entity.RefreshToken;
import uz.pdp.entity.User;
import uz.pdp.exception.InvalidTokenException;
import uz.pdp.repository.RefreshTokenRepository;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;

    @Value("${app.jwt.refresh-expiration}")
    private long refreshTokenDuration;

    /** Yangi refresh token yaratadi (bir nechta qurilmadan kirishga ruxsat) va muddati o'tganlarini tozalaydi. */
    @Transactional
    public RefreshToken createRefreshToken(User user) {

        refreshTokenRepository.deleteByExpiryDateBefore(Instant.now());

        RefreshToken refreshToken = RefreshToken.builder()
                .user(user)
                .token(UUID.randomUUID().toString())
                .expiryDate(
                        Instant.now().plusMillis(refreshTokenDuration)
                )
                .build();

        return refreshTokenRepository.save(refreshToken);
    }

    @Transactional
    public RefreshToken verifyExpiration(RefreshToken token) {

        if (token.getExpiryDate().isBefore(Instant.now())) {
            refreshTokenRepository.delete(token);

            throw new InvalidTokenException(
                    "Refresh token expired. Please login again."
            );
        }

        return token;
    }

    @Transactional(readOnly = true)
    public RefreshToken findByToken(String token) {

        return refreshTokenRepository.findByToken(token)
                .orElseThrow(() ->
                        new InvalidTokenException("Refresh token not found")
                );
    }

    @Transactional
    public void deleteByUserId(Long userId) {
        refreshTokenRepository.deleteByUserId(userId);
    }

    @Transactional
    public void deleteToken(String token) {

        refreshTokenRepository.findByToken(token)
                .ifPresent(refreshTokenRepository::delete);
    }
}
