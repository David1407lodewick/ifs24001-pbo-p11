package org.delcom.app.dto;

import org.delcom.app.entities.Role;

public class RegisterForm {
    private String name;
    private String email;
    private String password;
    private Role role; // Tambahan: ADMIN, PANITIA, atau MAHASISWA

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
}