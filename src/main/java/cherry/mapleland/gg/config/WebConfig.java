package cherry.mapleland.gg.config;

import io.micrometer.common.lang.NonNull;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(@NonNull CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedOrigins("http://localhost:3000")                        // front-end 주소
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")      // GET, POST, PUT, DELETE 등 허용
                        .allowCredentials(true);                                        // 세션 쿠키 허용
            }
        };
    }
}