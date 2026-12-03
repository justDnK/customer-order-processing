package com.daniel.graduation_project.service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Base64;
import java.util.HexFormat;

import org.springframework.stereotype.Service;

import com.daniel.graduation_project.exception.exceptions.InvalidTokenException;
import com.daniel.graduation_project.model.token_models.EmailVerificationToken;
import com.daniel.graduation_project.model.user_models.User;
import com.daniel.graduation_project.repository.token_repository.EmailVerificationTokenRepository;

import jakarta.transaction.Transactional;

@Service
public class EmailVerificationService {

    private final EmailVerificationTokenRepository tokenRepository;
    private final MailService mailService;

    public EmailVerificationService(EmailVerificationTokenRepository tokenRepository,
                                    MailService mailService) {
        this.tokenRepository = tokenRepository;
        this.mailService = mailService;
    }

    @Transactional
    public void sendVerification(User user) {
        if (user.getEmailVerified()) {
            return;
        }

        byte[] bytes = new byte[32];
        new SecureRandom().nextBytes(bytes);
        String rawToken = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);

        EmailVerificationToken token = new EmailVerificationToken();
        token.setUser(user);
        token.setgetTokenHash(hash(rawToken));
        token.setExpiresAt(Instant.now().plus(24, ChronoUnit.HOURS));
        tokenRepository.save(token);

        mailService.sendVerificationEmail(user.getEmail(), rawToken);
    }

    @Transactional
    public void verify(String rawToken) {
        EmailVerificationToken token = tokenRepository.findByTokenHash(hash(rawToken))
            .orElseThrow(() -> new InvalidTokenException("Invalid token"));

        if (token.getUsedAt() != null || token.getExpiresAt().isBefore(Instant.now())) {
            throw new InvalidTokenException("Token expired or already used");
        }

        token.setUsedAt(Instant.now());
        token.getUser().setEmailVerified(true);
        // TODO позже: привязать существующую карточку клиента или создать новую
    }

    private String hash(String raw) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256")
                .digest(raw.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }
}
