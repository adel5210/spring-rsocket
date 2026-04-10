package dev.adel.spring_rsocket.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.rsocket.RSocketRequester;
import org.springframework.util.MimeTypeUtils;
import reactor.util.retry.Retry;

import java.time.Duration;

@Configuration
public class ClientConfig {

    @Bean
    public RSocketRequester rSocketRequester(final @Value("${app.rsocket.host}") String host,
                                             final @Value("${app.rsocket.port:7000}") int port) {
        final RSocketRequester.Builder builder = RSocketRequester.builder();
        return builder
                .rsocketConnector(conn -> conn.reconnect(Retry.fixedDelay(2, Duration.ofSeconds(2))))
                .dataMimeType(MimeTypeUtils.APPLICATION_JSON)
                .tcp(host, port);
    }

}
