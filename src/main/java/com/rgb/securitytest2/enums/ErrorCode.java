package com.rgb.securitytest2.enums;

import lombok.Getter;

@Getter
public enum ErrorCode {
    UNAUTHORIZED("AUTH_001"),
    FORBIDDEN("AUTH_002"),
    USER_NOT_FOUND("AUTH_003"),
    USER_ALREADY_EXISTS("AUTH_004"),
    INVALID_TOKEN("AUTH_005"),
    TOKEN_EXPIRED("AUTH_006"),
    VALIDATION_ERROR("VALID_001"),
    INTERNAL_ERROR("SYS_001");

    private final String code;

    ErrorCode(String code) {
        this.code = code;
    }
}
