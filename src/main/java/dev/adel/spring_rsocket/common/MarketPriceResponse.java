package dev.adel.spring_rsocket.common;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MarketPriceResponse {
    private String symbol;
    private Double price;
}
