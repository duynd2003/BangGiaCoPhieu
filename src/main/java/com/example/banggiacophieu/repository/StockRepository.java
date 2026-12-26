package com.example.banggiacophieu.repository;

import com.example.banggiacophieu.entity.Stock;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockRepository extends JpaRepository<Stock, Long> {
}
