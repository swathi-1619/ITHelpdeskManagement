
package com.helpdesk.dto;

public class LoginResponseDTO {

    private String message;
    private int userId;
    private String username;
    private String role;
    private String token;

    public LoginResponseDTO() {
        super();
    }

    public LoginResponseDTO(String message, int userId,
            String username, String role, String token) {
        this.message = message;
        this.userId = userId;
        this.username = username;
        this.role = role;
        this.token = token;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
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

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
