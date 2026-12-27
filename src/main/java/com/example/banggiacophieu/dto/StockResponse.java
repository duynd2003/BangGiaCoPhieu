package com.example.banggiacophieu.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record StockResponse(
    String symbol,
    BigDecimal referencePrice,
    BigDecimal currentPrice,
    BigDecimal changePercent, 
    Long volume, 
    LocalDateTime updatedAt){
}
