package dev.jvmdocs.assistant.rest;

import org.springframework.boot.http.client.ClientHttpRequestFactoryBuilder;
import org.springframework.boot.http.client.HttpClientSettings;
import org.springframework.boot.restclient.RestClientCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

import java.time.Duration;

@Configuration
public class RestConfig {

    @Bean
    public RestClient restClient(RestClient.Builder builder, ClientLoggerRequestInterceptor requestInterceptor) {
        return builder
                .requestInterceptor(requestInterceptor)
                .build();
    }

    @Bean
    public RestClientCustomizer restClientCustomizer() {
        return restClientBuilder -> {
            var settings = HttpClientSettings.defaults()
                    .withReadTimeout(Duration.ofSeconds(30))
                    .withConnectTimeout(Duration.ofSeconds(30));
            restClientBuilder.requestFactory(ClientHttpRequestFactoryBuilder.httpComponents().build(settings));
        };
    }
}
