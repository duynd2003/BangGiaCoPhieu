package com.example.banggiacophieu.service;

import com.example.banggiacophieu.dto.StockResponse;
import com.example.banggiacophieu.entity.Stock;
import com.example.banggiacophieu.repository.StockRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

import static java.util.stream.Collectors.toList;

@Service
public class StockService {
    private final StockRepository stockRepository;
    
    public StockService(StockRepository stockRepository){
        this.stockRepository = stockRepository;
    }
    
    public List<StockResponse> getTopGainers(int k){
        return  stockRepository.findAll().stream().filter(stock -> stock.getChangePercent().compareTo(BigDecimal.ZERO) > 0)
                .sorted(Comparator.comparing(Stock::getChangePercent).reversed().thenComparing(Stock::getSymbol))
                        .limit(k).map(this::toResponse).toList();
    }
    
    // get top K stock with the largest price decrease 
    public List<StockResponse> getTopLosers(int k){
        return stockRepository.findAll().stream().filter(stock -> stock.getChangePercent().compareTo(BigDecimal.ZERO) < 0)
                .sorted(Comparator.comparing(Stock::getChangePercent).thenComparing(Stock::getSymbol)).limit(k).map(this::toResponse).toList();
    }

    public List<StockResponse> getTopVolume(int k) {
        return stockRepository.findAll().stream()
                .sorted(Comparator.comparing(Stock::getVolume).reversed().thenComparing(Stock::getSymbol)).limit(k).map(this::toResponse).toList();
    }
    
    private StockResponse toResponse(Stock stock){
        return new StockResponse(
                stock.getSymbol(),
                stock.getReferencePrice(),
                stock.getCurrentPrice(),
                stock.getChangePercent(),
                stock.getVolume(),
                stock.getUpdatedAt()
        );
    }
}
