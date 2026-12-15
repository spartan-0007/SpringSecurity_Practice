package com.spartan.Spring_Security.config;


import com.spartan.Spring_Security.entity.CustomUserDetails;
import com.spartan.Spring_Security.service.CustomUserDetailService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.security.oauth2.server.resource.authentication.ExpressionJwtGrantedAuthoritiesConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;


@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder(){

        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider(CustomUserDetailService customUserDetailService,PasswordEncoder passwordEncoder ){

        DaoAuthenticationProvider provider=new DaoAuthenticationProvider(customUserDetailService);

        provider.setPasswordEncoder(passwordEncoder);

        return provider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity httpSecurity,DaoAuthenticationProvider provider,JwtAuthenticationConverter jwtAuthenticationConverter
    ){

 httpSecurity.csrf(csrf->csrf.disable()).authenticationProvider(provider)
         //formLogin(Customizer.withDefaults())
         //httpBasic(Customizer.withDefaults())
         .authorizeHttpRequests(auth->
                 auth.requestMatchers("/api/user/register","/auth/login").permitAll()
                         .anyRequest().authenticated())


         .sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)

         )
         .oauth2ResourceServer(oauth2->oauth2.
                 jwt(jwt->jwt.jwtAuthenticationConverter(jwtAuthenticationConverter)));

 return httpSecurity.build();

    }

@Bean
    public SecretKey jwtSecretKey(@Value("${jwt.secret}") String secret){

        byte[] decodedKey= Base64.getDecoder().decode(secret);

        return new SecretKeySpec(decodedKey,"HmacSHA256");
}

@Bean
    public AuthenticationManager authenticationManager(DaoAuthenticationProvider authenticationProvider){

        return new ProviderManager(authenticationProvider);
}


@Bean
public JwtAuthenticationConverter jwtAuthenticationConverter(){

   JwtGrantedAuthoritiesConverter authoritiesConverter=new  JwtGrantedAuthoritiesConverter();

   authoritiesConverter.setAuthoritiesClaimName("authorities");


        authoritiesConverter.setAuthorityPrefix("");

        JwtAuthenticationConverter authenticationConverter=new JwtAuthenticationConverter();


    authenticationConverter.setJwtGrantedAuthoritiesConverter(authoritiesConverter);

    return authenticationConverter;


}



@Bean
public JwtEncoder jwtEncoder(
        SecretKey secreteKey){

    return NimbusJwtEncoder
            .withSecretKey(secreteKey).algorithm(MacAlgorithm.HS256)
            .build();

}


    @Bean
    public JwtDecoder jwtDecoder(
            SecretKey secretKey,
            @Value("${jwt.issuer}") String issuer) {

        NimbusJwtDecoder decoder =
                NimbusJwtDecoder
                        .withSecretKey(secretKey)
                        .macAlgorithm(MacAlgorithm.HS256)
                        .build();

        decoder.setJwtValidator(
                JwtValidators.createDefaultWithIssuer(
                        issuer
                )
        );

        return decoder;

}









}
