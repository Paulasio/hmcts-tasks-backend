package uk.gov.hmcts.tasks;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.Arrays;
import java.util.List;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final List<String> allowedOrigins;

    // Defaults to "*" if property missing
    public WebConfig(@Value("${app.cors.allowed-origins:*}") String originsCsv) {
        this.allowedOrigins = Arrays.stream(originsCsv.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        var reg = registry.addMapping("/api/**")
                .allowedMethods("GET", "POST", "PUT", "PATCH", "DELETE");

        boolean wildcardOnly = allowedOrigins.size() == 1 && "*".equals(allowedOrigins.get(0));

        if (wildcardOnly) {
            // With wildcard, credentials must be OFF
            reg.allowedOriginPatterns("*")
                    .allowCredentials(false);
        } else {
            // With explicit origins, credentials may be ON
            reg.allowedOrigins(allowedOrigins.toArray(String[]::new))
                    .allowCredentials(true);
        }
    }
}
