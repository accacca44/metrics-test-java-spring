package edu.bbte.idde.keim2152.spring.auth.payload;

import lombok.Data;

@Data
public class IntrospectResponse {
    private String username;
    private Long userId;
    private String role;

    public IntrospectResponse(String username, Long userId, String role) {
        this.username = username;
        this.userId = userId;
        this.role = role;
    }
}
