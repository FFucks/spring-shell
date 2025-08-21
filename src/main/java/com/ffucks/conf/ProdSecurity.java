package com.ffucks.conf;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("prod")
class ProdSecurity {

    @Bean
    SecurityFilterChain prod(HttpSecurity http) throws Exception {
        http
                .securityMatcher("/internal/**") // só aplica a essas rotas
                .authorizeHttpRequests(a -> a.anyRequest().denyAll());
        return http.build();
    }
}
