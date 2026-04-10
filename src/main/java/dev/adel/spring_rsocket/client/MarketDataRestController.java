package dev.adel.spring_rsocket.client;

import lombok.RequiredArgsConstructor;
import org.springframework.messaging.rsocket.RSocketRequester;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import dev.adel.spring_rsocket.common.MarketPriceRequest;
import dev.adel.spring_rsocket.common.MarketPriceResponse;

@RestController
@RequiredArgsConstructor
public class MarketDataRestController {

    private final RSocketRequester rSocketRequester;

    @GetMapping("/{stock}")
    public Mono<MarketPriceResponse> getMarketPrice(final @PathVariable("stock") String stock) {
        return rSocketRequester
                .route("marketPrice")
                .data(new MarketPriceRequest(stock))
                .retrieveMono(MarketPriceResponse.class);
    }

}
