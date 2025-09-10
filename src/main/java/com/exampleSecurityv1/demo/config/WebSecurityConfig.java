package com.exampleSecurityv1.demo.config;


import com.exampleSecurityv1.demo.service.CustomUserDetallisService;
import com.exampleSecurityv1.demo.utils.JwtUtil;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;


@EnableWebSecurity
@EnableMethodSecurity
@Configuration
public class WebSecurityConfig {

    private final CustomUserDetallisService userDetallisService;

    private final JwtUtil jwtUtil;

    public WebSecurityConfig( CustomUserDetallisService userDetallisService, JwtUtil jwtUtil) {
        this.userDetallisService = userDetallisService;
        this.jwtUtil = jwtUtil;
    }


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .securityMatcher("/api/v1/**")
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                                .requestMatchers("/api/v1/admin").hasAuthority("ADMIN")
                                .requestMatchers("/api/v1/user").hasAuthority("USER")
                                .anyRequest().authenticated()
                )
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(myjwt -> myjwt.decoder(jwtDecoder()))
                );

                //.formLogin(Customizer.withDefaults())
                //.httpBasic(Customizer.withDefaults());
        return http.build();


    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
        daoAuthenticationProvider.setUserDetailsService(userDetallisService);
        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());
        return daoAuthenticationProvider;
/*
//    public AuthenticationProvider authenticationProvider() {
//        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
//        authenticationProvider().setUserDetailsService(userDetallisService);
//        authenticationProvider().setPasswordEncoder(passwordEncoder());
// 
//        return authenticationProvider();
            
 */

    }

    @Bean
    public AuthenticationManager authenticationManagerBean(AuthenticationConfiguration cof ) throws Exception {
        return  cof.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return  new BCryptPasswordEncoder();
    }

    @Bean

    public JwtDecoder jwtDecoder() {

        return NimbusJwtDecoder.withSecretKey(jwtUtil.getSecretKey()).build();
    }
}
