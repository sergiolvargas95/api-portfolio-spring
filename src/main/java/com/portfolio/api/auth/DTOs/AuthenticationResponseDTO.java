package com.portfolio.api.auth.DTOs;

public class AuthenticationResponseDTO {
    
    private String accessToken;
    private String refreshToken;
    private int userId;
    private String username;

    public AuthenticationResponseDTO() {}

    public AuthenticationResponseDTO(String accessToken, String refreshToken, int userId, String username) {
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.userId = userId;
        this.username = username;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public static class Builder {
        private String accessToken;
        private String refreshToken;
        private int userId;
        private String username;

        public Builder accessToken(String accessToken) {
            this.accessToken = accessToken;
            return this;
        }

        public Builder refreshToken(String refreshToken) {
            this.refreshToken = refreshToken;
            return this;
        }

        public Builder userId(int userId) {
            this.userId = userId;
            return this;
        }

        public Builder username(String username) {
            this.username = username;
            return this;
        }

        public AuthenticationResponseDTO build() {
            return new AuthenticationResponseDTO(accessToken, refreshToken, userId, username);
        }
    }
}
