package com.example.tsuptonjv250825_md04_phamvanhoang.config;

import com.example.tsuptonjv250825_md04_phamvanhoang.security.UserDetailService;
import com.example.tsuptonjv250825_md04_phamvanhoang.security.jwt.CustomAccessDenied;
import com.example.tsuptonjv250825_md04_phamvanhoang.security.jwt.JwtAuthTokenFilter;
import com.example.tsuptonjv250825_md04_phamvanhoang.security.jwt.JwtEntryPoint;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {
    @Autowired
    private UserDetailService userDetailService;
    @Autowired
    private JwtEntryPoint jwtEntryPoint;
    @Autowired
    private JwtAuthTokenFilter jwtAuthTokenFilter;
    @Autowired
    private CustomAccessDenied customAccessDenied;
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
        return http.csrf(AbstractHttpConfigurer::disable)
                .authenticationProvider(authenticationProvider())
                .authorizeHttpRequests(auth->{
                    auth.requestMatchers(HttpMethod.POST,"/api/v1/auth/register").permitAll();
                    auth.requestMatchers(HttpMethod.POST,"/api/v1/auth/login").permitAll();
                    auth.requestMatchers(HttpMethod.GET,"/api/v1/auth/profile").hasAnyAuthority("ADMIN","CUSTOMER","STAFF");
                    auth.requestMatchers(HttpMethod.PUT,"/api/v1/auth/profile").hasAnyAuthority("ADMIN","CUSTOMER","STAFF");
                    auth.requestMatchers(HttpMethod.PUT,"/api/v1/auth/change-password").hasAnyAuthority("ADMIN","CUSTOMER","STAFF");
                    auth.requestMatchers(HttpMethod.PUT,"/api/v1/users").hasAnyAuthority("ADMIN","STAFF");
                    auth.requestMatchers(HttpMethod.GET,"/api/v1/users").hasAnyAuthority("ADMIN","STAFF");
                    auth.requestMatchers(HttpMethod.GET,"/api/v1/users/{id}").hasAnyAuthority("ADMIN","STAFF");
                    auth.requestMatchers(HttpMethod.PUT,"/api/v1/users/{id}").hasAnyAuthority("ADMIN","STAFF");
                    auth.requestMatchers(HttpMethod.PUT,"/api/v1/users/{id}/status").hasAnyAuthority("ADMIN");
                    auth.requestMatchers(HttpMethod.DELETE,"/api/v1/users/{id}").hasAnyAuthority("ADMIN");
                    auth.requestMatchers(HttpMethod.GET,"/api/v1/roles").hasAnyAuthority("ADMIN");
                    auth.requestMatchers(HttpMethod.POST,"/api/v1/roles").hasAnyAuthority("ADMIN");
                    auth.requestMatchers(HttpMethod.PUT,"/api/v1/roles/{id}").hasAnyAuthority("ADMIN");
                    auth.requestMatchers(HttpMethod.DELETE,"/api/v1/roles/{id}").hasAnyAuthority("ADMIN");
                    auth.requestMatchers(HttpMethod.GET,"/api/v1/user-roles").hasAnyAuthority("ADMIN");
                    auth.requestMatchers(HttpMethod.GET,"/api/v1/user-roles/{id}").hasAnyAuthority("ADMIN");
                    auth.requestMatchers(HttpMethod.PUT,"/api/v1/user-roles/{id}").hasAnyAuthority("ADMIN");
                    auth.requestMatchers(HttpMethod.POST,"/api/v1/customer-groups").hasAnyAuthority("ADMIN","STAFF");
                    auth.requestMatchers(HttpMethod.GET,"/api/v1/customer-groups").hasAnyAuthority("ADMIN","STAFF");
                    auth.requestMatchers(HttpMethod.PUT,"/api/v1/customer-groups/{id}").hasAnyAuthority("ADMIN","STAFF");
                    auth.requestMatchers(HttpMethod.DELETE,"/api/v1/customer-groups/{id}").hasAnyAuthority("ADMIN");
                    auth.requestMatchers(HttpMethod.POST,"/api/v1/customers").hasAnyAuthority("ADMIN","STAFF");
                    auth.requestMatchers(HttpMethod.GET,"/api/v1/customers").hasAnyAuthority("ADMIN","STAFF");
                    auth.requestMatchers(HttpMethod.GET,"/api/v1/customers/{id}").hasAnyAuthority("ADMIN","STAFF","CUSTOMER");
                    auth.requestMatchers(HttpMethod.PUT,"/api/v1/customers/{id}").hasAnyAuthority("ADMIN","STAFF","CUSTOMER");
                    auth.requestMatchers(HttpMethod.PUT,"/api/v1/customers/{id}/status").hasAnyAuthority("ADMIN","STAFF");
                    auth.requestMatchers(HttpMethod.DELETE,"/api/v1/customers/{id}").hasAnyAuthority("ADMIN");
                    auth.requestMatchers(HttpMethod.POST,"/api/v1/customers/{id}/purchases").hasAnyAuthority("ADMIN","STAFF");
                    auth.requestMatchers(HttpMethod.GET,"/api/v1/customers/{id}/purchases").hasAnyAuthority("ADMIN","STAFF");
                    auth.requestMatchers(HttpMethod.PUT,"/api/v1/customers/{id}/purchases/{purchaseId}").hasAnyAuthority("ADMIN","STAFF");
                    auth.requestMatchers(HttpMethod.DELETE,"/api/v1/customers/{id}/purchases/{purchaseId}").hasAnyAuthority("ADMIN");
                }).sessionManagement(auth->auth.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .exceptionHandling(exception->exception.authenticationEntryPoint(jwtEntryPoint).accessDeniedHandler(customAccessDenied))
                .addFilterBefore(jwtAuthTokenFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }
    @Bean
    public AuthenticationProvider authenticationProvider(){
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider(userDetailService);
        daoAuthenticationProvider.setPasswordEncoder(new BCryptPasswordEncoder());
        return daoAuthenticationProvider;
    }
}
