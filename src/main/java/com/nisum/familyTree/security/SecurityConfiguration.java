package com.nisum.familyTree.security;

import com.nisum.familyTree.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;


@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class SecurityConfiguration extends WebSecurityConfigurerAdapter {

    @Autowired
    private UserDetailsService userDetailsService;
    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;
    @Autowired
    private UserService userService;


    @Override
    protected void configure(HttpSecurity http) throws Exception {

        http.csrf().disable()
                .authorizeRequests()
                .antMatchers("/favicon.ico", "/css/**", "/js/**", "/fonts/**", "/webjars/**", "/json/all/**").permitAll()
                .antMatchers("/register").permitAll()
                .antMatchers("/validateUserName").permitAll()
                .antMatchers("/validateEmail").permitAll()
                .antMatchers("/confirm").permitAll()
                .antMatchers("/familyTree/add").permitAll()
                .antMatchers("/forgetPassword").permitAll()
                .anyRequest().fullyAuthenticated()
                .and()
                .addFilter(new JWTAuthenticationFilter(authenticationManager(), userService,bCryptPasswordEncoder))
                .addFilter(new JWTAuthorizationFilter(authenticationManager()))
                // this disables session creation on Spring Security,
                .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS);

    }

    @Override
    public void configure(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(userDetailsService).passwordEncoder(bCryptPasswordEncoder);
    }

    @Bean
    CorsConfigurationSource corsConfigurationSource() {

        List<String> list = Stream.of("Authorization", "Cache-Control", "Content-Type", "Access-Control-Expose-Headers", "Access-Token").collect(Collectors.toList());

        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowCredentials(true);
        configuration.addAllowedOrigin("*");
        configuration.addAllowedHeader("Content-Type");
        configuration.addAllowedHeader("x-xsrf-token");
        configuration.addAllowedHeader("Authorization");
        configuration.addAllowedHeader("Access-Control-Allow-Headers");
        configuration.addAllowedHeader("Origin");
        configuration.addAllowedHeader("Accept");
        configuration.addAllowedHeader("X-Requested-With");
        configuration.addAllowedHeader("Access-Control-Request-Method");
        configuration.addAllowedHeader("Access-Control-Request-Headers");
        configuration.addAllowedMethod("OPTIONS");
        configuration.addAllowedMethod("GET");
        configuration.addAllowedMethod("PUT");
        configuration.addAllowedMethod("POST");
        configuration.addAllowedMethod("DELETE");

        configuration.setAllowedHeaders(list);

        configuration.addExposedHeader("*");
        configuration.addExposedHeader("Content-Type");
        configuration.addExposedHeader("x-xsrf-token");
        configuration.addExposedHeader("Authorization");
        configuration.addExposedHeader("Access-Control-Allow-Headers");
        configuration.addExposedHeader("Origin");
        configuration.addExposedHeader("Accept");
        configuration.addExposedHeader("X-Requested-With");
        configuration.addExposedHeader("Access-Control-Request-Method");
        configuration.addExposedHeader("Access-Control-Request-Headers");
        configuration.addExposedHeader("OPTIONS");
        configuration.addExposedHeader("GET");
        configuration.addExposedHeader("PUT");
        configuration.addExposedHeader("POST");
        configuration.addExposedHeader("DELETE");
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;

    }
}