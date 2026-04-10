package dev.adel.spring_rsocket.client;

import lombok.RequiredArgsConstructor;
import org.springframework.messaging.rsocket.RSocketRequester;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class MarketDataRestController {

    private final RSocketRequester rSocketRequester;

    @GetMapping("/{stock}")
    public Mono<Map> getMarketPrice(final @PathVariable("stock") String stock) {
        return rSocketRequester
                .route("marketPrice")
                .data(new HashMap<>(){{
                    put("stock", stock);
                }})
                .retrieveMono(Map.class);
    }

}
