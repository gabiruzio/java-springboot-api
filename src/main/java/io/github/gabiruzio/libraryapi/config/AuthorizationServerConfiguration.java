package io.github.gabiruzio.libraryapi.config;

import com.nimbusds.oauth2.sdk.token.AccessToken;
import io.github.gabiruzio.libraryapi.security.CustomAuthentication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.oauth2.resourceserver.OAuth2ResourceServerSecurityMarker;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.server.authorization.OAuth2TokenType;
import org.springframework.security.oauth2.server.authorization.config.annotation.web.configuration.OAuth2AuthorizationServerConfiguration;
import org.springframework.security.oauth2.server.authorization.config.annotation.web.configurers.OAuth2AuthorizationServerConfigurer;
import org.springframework.security.oauth2.server.authorization.settings.AuthorizationServerSettings;
import org.springframework.security.oauth2.server.authorization.settings.ClientSettings;
import org.springframework.security.oauth2.server.authorization.settings.OAuth2TokenFormat;
import org.springframework.security.oauth2.server.authorization.settings.TokenSettings;
import org.springframework.security.oauth2.server.authorization.token.JwtEncodingContext;
import org.springframework.security.oauth2.server.authorization.token.OAuth2TokenCustomizer;
import org.springframework.security.web.SecurityFilterChain;

import javax.naming.Context;
import java.time.Duration;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Configuration
@EnableWebSecurity
public class AuthorizationServerConfiguration {

    @Bean
    @Order(1)
    public SecurityFilterChain authServerSecurityFilterChain(HttpSecurity http) throws Exception {

        OAuth2AuthorizationServerConfiguration.applyDefaultSecurity(http);

        http
            .getConfigurer(OAuth2AuthorizationServerConfigurer.class)
            .oidc(Customizer.withDefaults());

        http.oauth2ResourceServer(oauth2 -> oauth2.jwt(Customizer.withDefaults()));
        http.formLogin(configurer -> {
            configurer.loginProcessingUrl("/login");
        });

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(10);
    }

    @Bean
    public TokenSettings tokenSettings() {
        return TokenSettings
                .builder()
                .accessTokenFormat(OAuth2TokenFormat.SELF_CONTAINED)
                .accessTokenTimeToLive(Duration.ofMinutes(60))
                // time to live of refresh token must be >>>> time to life of access token
                .refreshTokenTimeToLive(Duration.ofMinutes(90))
                .build();
    }

    @Bean
    public ClientSettings clientSettings() {
        return ClientSettings
                .builder()
                .requireAuthorizationConsent(false)
                .build();
    }
    //t
    @Bean
    public AuthorizationServerSettings authorizationServerSettings() {
        return AuthorizationServerSettings
                .builder()
                // to get token
                .tokenEndpoint("/oauth2/token")

                // to check token status
                .tokenIntrospectionEndpoint("/oauth2/introspection")

                // to revoke token validate
                .tokenRevocationEndpoint("/oauth2/revoke")

                // authorization code
                .authorizationEndpoint("/oauth2/authorize")

                // user information
                .oidcUserInfoEndpoint("/oauth2/userinfo")

                // to get public key to check token signature
                .jwkSetEndpoint("/oauth2/jwks")

                // to logout
                .oidcLogoutEndpoint("/oauth2/logout")

                .build();
    }

    @Bean
    public OAuth2TokenCustomizer<JwtEncodingContext> oAuth2TokenCustomizer() {
        return context -> {
            var principal = context.getPrincipal();

            if(principal instanceof CustomAuthentication authentication) {
                OAuth2TokenType tokenType = context.getTokenType();
                if(OAuth2TokenType.ACCESS_TOKEN.equals(tokenType)) {
                    Collection<? extends GrantedAuthority> authoritiesSource = authentication.getAuthorities();
                    List<String> authorities
                            = authoritiesSource.stream().map(GrantedAuthority::getAuthority).collect(Collectors.toList());

                    context
                            .getClaims()
                            .claim("authorities", authorities)
                            .claim("email", authentication.getUser().getEmail())
                            .claim("id", authentication.getUser().getId());
                }
            }
        };
    }
}
