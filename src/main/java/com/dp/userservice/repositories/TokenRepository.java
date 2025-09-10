package com.dp.userservice.repositories;

import com.dp.userservice.models.Token;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.Optional;

@Repository
public interface TokenRepository extends JpaRepository<Token, Long> {
    Optional<Token> findByToken(String token);

    Optional<Token> findByTokenAndDeletedEquals(String token, boolean b);

    Optional<Token> findByTokenAndDeletedEqualsAndExpiryDateGreaterThan(String token, boolean b, Date date);
}
