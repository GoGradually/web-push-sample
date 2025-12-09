package me.webpushsample.config;

import nl.martijndwars.webpush.PushService;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.security.GeneralSecurityException;
import java.security.Security;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Value("${vapid.key.public}")
    public String VAPID_PUBLIC_KEY;
    @Value("${vapid.key.private}")
    private String VAPID_PRIVATE_KEY;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("http://localhost:5173")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true);
    }

    @Bean
    public PushService pushService() throws GeneralSecurityException {
        Security.addProvider(new BouncyCastleProvider());
        return new PushService(VAPID_PUBLIC_KEY, VAPID_PRIVATE_KEY);
    }
}
