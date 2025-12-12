package org.delcom.app.interceptors;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.delcom.app.configs.AuthContext;
import org.delcom.app.entities.AuthToken;
import org.delcom.app.entities.User;
import org.delcom.app.repositories.UserRepository;
import org.delcom.app.services.AuthTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Autowired
    private AuthTokenService authTokenService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AuthContext authContext;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        
        // 1. Ambil Header Authorization
        String authHeader = request.getHeader("Authorization");

        // 2. Cek apakah formatnya "Bearer <token>"
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String tokenString = authHeader.substring(7); // Hapus kata "Bearer "

            // 3. Validasi Token via Service
            AuthToken authToken = authTokenService.validateToken(tokenString);

            if (authToken != null) {
                // 4. Jika Token Valid, ambil data User dari Database
                User user = userRepository.findById(authToken.getUserId()).orElse(null);

                if (user != null) {
                    // 5. Simpan User ke AuthContext (Session sementara per request)
                    authContext.setCurrentUser(user);
                    
                    // Opsional: Simpan juga ID di attribute agar mudah diakses jika perlu
                    request.setAttribute("X-User-Id", user.getId());
                }
            }
        }
        
        // Return true artinya request diteruskan ke Controller.
        // Kita return true meskipun tidak ada token, karena validasi "Boleh masuk atau tidak"
        // diatur oleh SecurityConfig atau logika di dalam Controller masing-masing.
        return true;
    }
}