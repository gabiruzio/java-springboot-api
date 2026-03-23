package io.github.gabiruzio.libraryapi.security;

import io.github.gabiruzio.libraryapi.model.User;
import io.github.gabiruzio.libraryapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CustomAuthenticationProvider implements AuthenticationProvider {

    private final UserService userService;
    private final PasswordEncoder encoder;

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        String login = authentication.getName();
        String password = authentication.getCredentials().toString();

        User userFound = userService.findByLogin(login);

        if (userFound == null) {
            throw new UsernameNotFoundException("User/or password incorrect");
        }

        String hashedPassword = encoder.encode(password);
        boolean matches = encoder.matches(password, userFound.getPassword());

        if(!matches) {
            throw new UsernameNotFoundException("User/or password incorrect");
        }

        return new CustomAuthentication(userFound);
    }

    @Override
    public boolean supports(Class<?> authentication) {

        return authentication.isAssignableFrom(UsernamePasswordAuthenticationToken.class);
    }
}
