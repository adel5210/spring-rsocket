package dev.adel.spring_rsocket.server;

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
    public Map<String, Object> getMarketPrice(final String data){
        return new HashMap<>(){{
           put("symbol", data);
           put("price", marketPriceMap.getOrDefault(data,0.0));
        }};
    }

}
