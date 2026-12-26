CREATE TABLE IF NOT EXISTS stocks(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    symbol VARCHAR(20) NOT NULL UNIQUE,
    reference_price DECIMAL(15,2) NOT NULL,
    current_price DECIMAL(15,2) NOT NULL,
    change_percent DECIMAL(10,4) NOT NULL,
    volume BIGINT NOT NULL,
    updated_at DATETIME NOT NULL,
    
    CHECK (reference_price > 0),
    CHECK (current_price > 0),
    CHECK (volume >= 0)
);