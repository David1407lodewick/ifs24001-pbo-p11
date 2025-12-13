package org.delcom.app.configs;

import org.delcom.app.entities.User;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

/**
 * Class ini berfungsi untuk menampung data User yang sedang Login.
 * Data diisi oleh Filter/Interceptor setelah cek Token.
 */
@Component
@RequestScope
public class AuthContext {
    private User currentUser;

    public User getCurrentUser() {
        return currentUser;
    }

    public void setCurrentUser(User currentUser) {
        this.currentUser = currentUser;
    }
    
    // Helper untuk cek apakah ada user login
    public boolean isAuthenticated() {
        return currentUser != null;
    }
}