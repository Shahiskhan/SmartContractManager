package com.scm.scms.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.scm.scms.services.impl.SecurityCustomUserDetailService;

@Configuration
public class SecurityConfig {

    @Autowired
    public OauthenticationSuccessHandler  handler;

@Autowired
SecurityCustomUserDetailService userdetail;

      @Bean
    public AuthenticationProvider authenticationProvider(){
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
        daoAuthenticationProvider.setUserDetailsService(userdetail);
        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());
        return daoAuthenticationProvider;
    }

@Bean
public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{

    httpSecurity.authorizeHttpRequests(authurze ->{

        authurze.requestMatchers("/user/**").authenticated();
        authurze.anyRequest().permitAll();

    });
 httpSecurity.formLogin(formlogin ->{

    formlogin.loginPage("/login")
    .loginProcessingUrl("/authinticate")
    .successForwardUrl("/user/profile")
    .failureForwardUrl("/login?error=true");
    
    formlogin.usernameParameter("email");
    formlogin.passwordParameter("password");
 });

 httpSecurity.csrf(AbstractHttpConfigurer::disable);

 httpSecurity.logout(logoutform -> {
    logoutform.logoutUrl("/logout");
    logoutform.logoutSuccessUrl("/login?logout=true");
 });


 httpSecurity.oauth2Login(outh2 ->{
    outh2.loginPage("/login");
    outh2.successHandler(handler);
   // outh2.loginProcessingUrl("/login?login=true");
  // outh2.defaultSuccessUrl("/login?login=true");
 });

    return httpSecurity.build();
}
    @Bean
public PasswordEncoder passwordEncoder(){
    return new BCryptPasswordEncoder();
}

}
