package com.paygo.global.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {

    // 공통
    INVALID_INPUT(HttpStatus.BAD_REQUEST, "C001", "입력값이 올바르지 않습니다."),
    CONCURRENT_UPDATE(HttpStatus.CONFLICT, "C002", "다른 요청이 먼저 처리되었습니다. 다시 시도해주세요."),
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "C999", "서버 오류가 발생했습니다."),

    // 지갑
    WALLET_NOT_FOUND(HttpStatus.NOT_FOUND, "W001", "지갑을 찾을 수 없습니다."),
    CHARGE_AMOUNT_OUT_OF_RANGE(HttpStatus.BAD_REQUEST, "W002", "충전 가능 금액 범위를 벗어났습니다."),
    INSUFFICIENT_BALANCE(HttpStatus.BAD_REQUEST, "W003", "잔액이 부족합니다.");

    private final HttpStatus status; // HTTP 상태 코드
    private final String code; // 프론트가 구분할 에러 코드
    private final String message; // 사용자에게 보여줄 문구
}
