
package com.helpdesk.dto;

public class EmployeeDTO {

    private int userId;
    private String fullName;
    private String username;
    private String email;
    private String department;
    private String phoneNumber;

    public EmployeeDTO() {
        super();
    }

    public EmployeeDTO(int userId, String fullName, String username,
            String email, String department, String phoneNumber) {
        this.userId = userId;
        this.fullName = fullName;
        this.username = username;
        this.email = email;
        this.department = department;
        this.phoneNumber = phoneNumber;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
