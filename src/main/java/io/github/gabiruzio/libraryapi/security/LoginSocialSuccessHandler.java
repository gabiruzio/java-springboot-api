package io.github.gabiruzio.libraryapi.security;

import io.github.gabiruzio.libraryapi.model.User;
import io.github.gabiruzio.libraryapi.service.UserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.SavedRequestAwareAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
public class LoginSocialSuccessHandler extends SavedRequestAwareAuthenticationSuccessHandler {

    private static final String DEFAULT_PASSWORD = "321";

    private final UserService userService;

    @Override
    public void onAuthenticationSuccess(
            HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication) throws ServletException, IOException {

        OAuth2AuthenticationToken oauth2AuthenticationToken = (OAuth2AuthenticationToken) authentication;
        OAuth2User oAuth2User = oauth2AuthenticationToken.getPrincipal();

        String email = oAuth2User.getAttribute("email");

        // altero a auth para a minha(email->database)
        User user = userService.findByEmail(email);

        if(user == null) {
            user = registerUser(email);
        }

        CustomAuthentication customAuthentication = new CustomAuthentication(user);

        SecurityContextHolder.getContext().setAuthentication(customAuthentication);

        super.onAuthenticationSuccess(request, response, customAuthentication);
    }

    private User registerUser(String email) {
        User user = new User();
        user.setEmail(email);
        user.setLogin(getLoginFromEmail(email));
        user.setPassword(DEFAULT_PASSWORD);
        user.setRoles(List.of("USER"));

        userService.save(user);
        return user;
    }

    private String getLoginFromEmail(String email) {
        return email.substring(0, email.indexOf("@"));
        //return email.split("@")[0];
    }
}
