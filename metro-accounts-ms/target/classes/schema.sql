CREATE TABLE customers (
    customer_number BIGINT AUTO_INCREMENT PRIMARY KEY,
    customer_name VARCHAR(100) NOT NULL,
    customer_mobile VARCHAR(15) NOT NULL,
    customer_email VARCHAR(100) NOT NULL,
    address1 VARCHAR(255),
    address2 VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE savings_accounts (
    account_number BIGINT AUTO_INCREMENT PRIMARY KEY,
    customer_number BIGINT NOT NULL,
    account_type VARCHAR(50),
    available_balance DECIMAL(15,2),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (customer_number) REFERENCES customers(customer_number)
);
