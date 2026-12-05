package tech.buildrun.springsecurity.controller.token.dto;

public record LoginRequest(
        String username,
        String password
) {
}
