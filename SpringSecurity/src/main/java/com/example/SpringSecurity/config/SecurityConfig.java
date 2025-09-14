package com.example.SpringSecurity.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cglib.proxy.NoOp;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.CsrfConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private
    UserDetailsService userDetailService;

    @Autowired
    private JwtFilter jwtFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        /*
            http.csrf(customizer -> customizer.disable());
            http.authorizeHttpRequests(request -> request.anyRequest().authenticated());
            http.formLogin(Customizer.withDefaults());
            http.httpBasic(Customizer.withDefaults()); // for the REST API's & provides the pop-up for the login
            http.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
            return http.build();
        */
        // imperative
        // this is a functional component so it can be written using the lambda functions
        /*
            Customizer<CsrfConfigurer<HttpSecurity>> csrfCust = new Customizer<CsrfConfigurer<HttpSecurity>>() {
                @Override
                public void customize(CsrfConfigurer<HttpSecurity> httpSecurityCsrfConfigurer) {
                    httpSecurityCsrfConfigurer.disable();
                }
            };
            http.csrf(csrfCust);
        */
        // the above code is equal to "http.csrf(customizer -> customizer.disable())"

        return http
                .csrf(customizer -> customizer.disable())
                // .authorizeHttpRequests(request->request.anyRequest().authenticated()) // needs basic auth for all request
                .authorizeHttpRequests(request->
                        request
                                .requestMatchers("register","login").permitAll()
                                .anyRequest().authenticated()
                )
                .httpBasic(Customizer.withDefaults())
                .sessionManagement(session->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class) // JWT Filter
                .build();
    }

    // This checks with the mentioned username and password for authentication
    /*
        @Bean
        public UserDetailsService userDetailsService(){
            User user1 = (User) User
                    .withDefaultPasswordEncoder()
                    .username("yash")
                    .password("y@123")
                    .roles("user")
                    .build();

            User user2 = (User) User
                    .withDefaultPasswordEncoder()
                    .username("akash")
                    .password("a@123")
                    .roles("admin")
                    .build();

            return new InMemoryUserDetailsManager(user1,user2);
        }
     */

    @Bean
    public AuthenticationProvider authenticationProvider(){
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        // provider.setPasswordEncoder(NoOpPasswordEncoder.getInstance()); // directly checks with the password provided
        provider.setPasswordEncoder(new BCryptPasswordEncoder()); // password converts to bcrypt and checks with it
        provider.setUserDetailsService(userDetailService);
        return provider;
    }


    @Bean
    // this authentication manager talks with the authentication provider
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
