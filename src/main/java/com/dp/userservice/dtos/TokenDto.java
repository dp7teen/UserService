package com.dp.userservice.dtos;

import com.dp.userservice.models.Token;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class TokenDto {
    private String token;
    private Date expiryDate;

    public static TokenDto from(Token token) {
        TokenDto dto = new TokenDto();
        dto.setToken(token.getToken());
        dto.setExpiryDate(token.getExpiryDate());
        return dto;
    }
}
