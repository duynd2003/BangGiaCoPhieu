package com.example.banggiacophieu.initializer;

import com.example.banggiacophieu.entity.Stock;
import com.example.banggiacophieu.repository.StockRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Component
public class StockDataInitializer implements ApplicationRunner {

    private final StockRepository stockRepository;

    private final Random random = new Random(1000);

    public StockDataInitializer(StockRepository stockRepository) {
        this.stockRepository = stockRepository;
    }

    private Stock generateStock(int index) {

        Stock stock = new Stock();

        stock.setSymbol(String.format("STK%06d", index));

        BigDecimal referencePrice =
                BigDecimal.valueOf(random.nextInt(10_000, 200_001));

        BigDecimal fluctuation =
                BigDecimal.valueOf(random.nextInt(-700, 701), 4);

        BigDecimal currentPrice = referencePrice
                .multiply(BigDecimal.ONE.add(fluctuation))
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal changePercent = currentPrice
                .subtract(referencePrice)
                .multiply(BigDecimal.valueOf(100))
                .divide(referencePrice, 4, RoundingMode.HALF_UP);

        stock.setReferencePrice(referencePrice);
        stock.setCurrentPrice(currentPrice);
        stock.setChangePercent(changePercent);

        stock.setVolume(random.nextLong(100, 10_000_001));

        stock.setUpdatedAt(LocalDateTime.now());

        return stock;
    }

    @Override
    public void run(ApplicationArguments args) {

        if (stockRepository.count() > 0) {
            return;
        }

        int totalRecords = 100_000;
        int batchSize = 1_000;

        List<Stock> batch = new ArrayList<>(batchSize);

        long startTime = System.nanoTime();

        for (int i = 1; i <= totalRecords; i++) {

            batch.add(generateStock(i));

            if (batch.size() == batchSize || i == totalRecords) {

                stockRepository.saveAll(batch);

                batch.clear();

                System.out.println("Inserted: " + i + " stocks");
            }
        }

        long duration = (System.nanoTime() - startTime) / 1_000_000;

        System.out.println("Total time: " + duration + " ms");
    }
}
