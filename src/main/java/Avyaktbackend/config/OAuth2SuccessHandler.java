package Avyaktbackend.config;

import Avyaktbackend.Service.JwtService;
import Avyaktbackend.Service.UserService;
import Avyaktbackend.entity.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;



import java.io.IOException;

@Component
public class OAuth2SuccessHandler implements AuthenticationSuccessHandler {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtService jwtService;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,HttpServletResponse response, Authentication authentication) 
    		throws IOException, ServletException {

        OAuth2User oauthUser = (OAuth2User) authentication.getPrincipal();
        System.out.println("OAuth User :"+ oauthUser);
        String email = oauthUser.getAttribute("email");
        String name = oauthUser.getAttribute("name");
        User user = userService.saveOrUpdateUser(email, name);
        String token = jwtService.generateToken(user);
        if (user.getPassword() == null) {
            response.sendRedirect("http://localhost:5175/set-password?token=" + token);
        } else {
        	response.sendRedirect("http://localhost:5175/oauth-success?token=" + token);
        }
    }
}