package com.ffucks.conf;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile({"dev","test"})
class NonProdSecurity {

    @Bean
    SecurityFilterChain nonProd(HttpSecurity http) throws Exception {
        http
                .securityMatcher("/internal/**")
                .authorizeHttpRequests(a -> a.anyRequest().permitAll());
        return http.build();
    }
}
