package tech.buildrun.springsecurity.controller.token.dto;

public record LoginResponse(String accessToken, Long expiresIn) {
}
