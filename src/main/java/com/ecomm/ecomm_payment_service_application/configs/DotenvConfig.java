package com.ecomm.ecomm_payment_service_application.configs;

import io.github.cdimascio.dotenv.Dotenv;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DotenvConfig {

    @PostConstruct
    public void loadEnvVariables() {
        Dotenv dotenv = Dotenv.configure().directory("./").ignoreIfMissing().load();

        dotenv.entries().forEach((e) -> {
            System.setProperty(e.getKey(), e.getValue());
        });
    }
}
