INSERT INTO customers (
    customer_number,
    customer_name,
    customer_mobile,
    customer_email,
    address1,
    address2
) VALUES
(2025101400001, 'John Doe', '09171234567', 'johndoe@gmail.com', '123 Main St', 'Makati City'),
(2025101400002, 'Jane Smith', '09981234567', 'janesmith@yahoo.com', '45 Park Avenue', 'Quezon City'),
(2025101400003, 'Carlos Reyes', '09081234567', 'carlos.reyes@hotmail.com', 'Unit 5, Green Tower', 'Pasig City'),
(2025101400004, 'Anna Lim', '09221234567', 'anna.lim@gmail.com', '89 River Drive', 'Taguig City'),
(2025101400005, 'Mark Santos', '09331234567', 'mark.santos@gmail.com', 'Lot 4, Rose Street', 'Cebu City');

INSERT INTO savings_accounts (
    account_number, customer_number, account_type, available_balance
) VALUES
(10001, 2025101400001, 'Savings', 500.00),
(10002, 2025101400001, 'Checking', 1200.00);

