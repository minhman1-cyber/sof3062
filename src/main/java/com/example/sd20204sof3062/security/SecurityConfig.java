package com.example.sd20204sof3062.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import org.springframework.security.web.csrf.CsrfTokenRequestAttributeHandler;

import java.util.ArrayList;
import java.util.List;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

//    @Bean
//    public UserDetailsService inMemoryAuthentication(){
//        List<UserDetails> listAccounts = new ArrayList<>();
//        UserDetails userDetails1 = User
//                .withUsername("user")
//                .password(passwordEncoder().encode("123")).build();
//        listAccounts.add(userDetails1);
//        UserDetails userDetails2 = User
//                .withUsername("use2")
//                .password(passwordEncoder().encode("123")).build();
//        listAccounts.add(userDetails2);
//        return new InMemoryUserDetailsManager(listAccounts);
//    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception{
        CsrfTokenRequestAttributeHandler requestHandler = new CsrfTokenRequestAttributeHandler();
        requestHandler.setCsrfRequestAttributeName("_csrf");

        httpSecurity
                .cors(Customizer.withDefaults())
                .csrf(csrf -> csrf.disable()
                )
                .addFilterAfter(new CsrfCookieFilter(), BasicAuthenticationFilter.class)
                .authorizeHttpRequests(
                auth -> auth
                        .requestMatchers("/sinhvien/**").permitAll()
                        .requestMatchers("/v1/user/**").hasRole("USER")
                        .requestMatchers("/v1/admin/**").hasRole("ADMIN")
                        .requestMatchers("/v1/public/**", "/register/**").permitAll()
                        .anyRequest().authenticated()
        ).formLogin(Customizer.withDefaults())
         .httpBasic(Customizer.withDefaults())
         .logout(Customizer.withDefaults());

        return httpSecurity.build();
    }



}
