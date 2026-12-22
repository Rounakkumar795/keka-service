package com.rounak.keka.client;

import java.time.Duration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

// tells Spring this class creates beans (shared objects)
@Configuration
public class HttpClientConfig {

    // one shared RestClient for all outbound calls; Spring injects it wherever needed
    @Bean
    public RestClient restClient() {
        // the factory is where timeouts are set
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        // give up if we can't even connect within 2 seconds
        factory.setConnectTimeout(Duration.ofSeconds(2));
        // give up if the other service takes more than 5 seconds to reply
        factory.setReadTimeout(Duration.ofSeconds(5));
        // build the client using these timeouts
        return RestClient.builder()
                .requestFactory(factory)
                .build();
    }
}