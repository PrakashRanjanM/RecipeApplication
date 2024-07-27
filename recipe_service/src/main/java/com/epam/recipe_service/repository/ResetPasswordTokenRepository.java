package com.epam.recipe_service.repository;

import com.epam.recipe_service.entity.PasswordResetToken;
import com.epam.recipe_service.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ResetPasswordTokenRepository extends JpaRepository<PasswordResetToken, Integer> {
    Optional<PasswordResetToken> findByEmail(String email);
    void deleteByEmail(String email);
}
