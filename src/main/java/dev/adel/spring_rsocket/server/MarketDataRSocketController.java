package dev.adel.spring_rsocket.server;

import dev.adel.spring_rsocket.common.MarketPriceRequest;
import dev.adel.spring_rsocket.common.MarketPriceResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequiredArgsConstructor
public class MarketDataRSocketController {

    private final Map<String, Double> marketPriceMap = new HashMap<>();

    @MessageMapping("marketPrice")
    public Mono<MarketPriceResponse> getMarketPrice(final MarketPriceRequest request) {
        Double price = marketPriceMap.getOrDefault(request.getStock(), 0.0);
        return Mono.just(new MarketPriceResponse(request.getStock(), price));
    }

}
