package com.example.banggiacophieu.controller;

import com.example.banggiacophieu.dto.StockResponse;
import com.example.banggiacophieu.service.StockService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/stocks")
public class StockController {
    private final StockService stockService;
    
    public StockController(StockService stockService) {
        this.stockService = stockService;
    }
    
    @GetMapping("/top-gainers")
    public List<StockResponse> getTopGainers(@RequestParam(defaultValue = "10") int k){
        validateK(k);
        return stockService.getTopGainers(k);
    }
    
    @GetMapping("/top-losers")
    public List<StockResponse> getTopLosers(@RequestParam(defaultValue = "10") int k){
        validateK(k);
        return stockService.getTopLosers(k);
    }

    @GetMapping("/top-volume")
    public List<StockResponse> getTopVolume(
            @RequestParam(defaultValue = "10") int k) {
        validateK(k);
        return stockService.getTopVolume(k);
    }

    private void validateK(int k) {
        if (k < 1 || k > 1000) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "K must be between 1 and 1000"
            );
        }
    }
}
