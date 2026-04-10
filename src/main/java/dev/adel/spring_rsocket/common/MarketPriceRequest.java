package dev.adel.spring_rsocket.common;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MarketPriceRequest {
    private String stock;
}
