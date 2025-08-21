package com.ffucks;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {
    public static void main(String[] args) {
        var app = new SpringApplication(DemoApplication.class);
        app.setDefaultProperties(java.util.Map.of("spring.profiles.default", "prod"));
        var ctx = app.run(args);
        System.out.println("Active profiles: " + Arrays.toString(ctx.getEnvironment().getActiveProfiles()));
    }
}
