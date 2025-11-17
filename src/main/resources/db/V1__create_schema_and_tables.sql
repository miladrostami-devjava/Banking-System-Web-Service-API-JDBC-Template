
CREATE SCHEMA IF NOT EXISTS online_bank;

CREATE TABLE IF NOT EXISTS online_bank.account (
                                                   id BIGSERIAL PRIMARY KEY,
                                                   sort_code VARCHAR(16) NOT NULL,
    account_number VARCHAR(32) NOT NULL,
    current_balance NUMERIC(19,4) NOT NULL DEFAULT 0,
    bank_name VARCHAR(100),
    owner_name VARCHAR(100),
    UNIQUE (sort_code, account_number)
    );

CREATE SEQUENCE IF NOT EXISTS online_bank.transaction_sequence START 1;

CREATE TABLE IF NOT EXISTS online_bank.transaction (
                                                       id BIGINT DEFAULT nextval('online_bank.transaction_sequence') PRIMARY KEY,
    source_account_id BIGINT,
    target_account_id BIGINT,
    target_owner_name VARCHAR(100),
    amount NUMERIC(19,4),
    initiation_date TIMESTAMP WITHOUT TIME ZONE,
    completion_date TIMESTAMP WITHOUT TIME ZONE,
    reference VARCHAR(255),
    latitude DOUBLE PRECISION,
    longitude DOUBLE PRECISION
    );



INSERT INTO online_bank.account (id, sort_code, account_number, current_balance, bank_name, owner_name)
VALUES
    (1, 'SC-1001', 'ACC-2024001', 12500.45, 'Global Bank', 'Milad Rostami'),
    (2, 'SC-1002', 'ACC-2024002', 8500.00, 'Future Bank', 'Melika Rabani'),
    (3, 'SC-1003', 'ACC-2024003', 43200.10, 'Digital Bank', 'Arman Khalili'),
    (4, 'SC-1004', 'ACC-2024004', 2500.99, 'NextGen Bank', 'Sara Mohammadi'),
    (5, 'SC-1005', 'ACC-2024005', 91500.55, 'Trust Bank', 'Mohsen Saeedi'),
    (6, 'SC-1006', 'ACC-2024006', 1500.00, 'City Bank', 'Reza Jalali'),
    (7, 'SC-1007', 'ACC-2024007', 32000.10, 'Future Bank', 'Negin Farahani'),
    (8, 'SC-1008', 'ACC-2024008', 7450.75, 'Digital Bank', 'Sahar Mazaheri'),
    (9, 'SC-1009', 'ACC-2024009', 125000.00, 'Capital Bank', 'Ali Nazari'),
    (10, 'SC-1010', 'ACC-2024010', 980.40, 'City Bank', 'Samira Shahi'),
    (11, 'SC-1011', 'ACC-2024011', 56900.00, 'Trust Bank', 'Farid Hashemi'),
    (12, 'SC-1012', 'ACC-2024012', 2220.99, 'Digital Bank', 'Zahra Hasani'),
    (13, 'SC-1013', 'ACC-2024013', 44000.25, 'NextGen Bank', 'Peyman Akbari'),
    (14, 'SC-1014', 'ACC-2024014', 75000.00, 'Global Bank', 'Elmira Khosravi'),
    (15, 'SC-1015', 'ACC-2024015', 34900.00, 'Future Bank', 'Shayan Moradi'),
    (16, 'SC-1016', 'ACC-2024016', 850.75, 'City Bank', 'Navid Ghasemi'),
    (17, 'SC-1017', 'ACC-2024017', 6200.20, 'Trust Bank', 'Mina Ghaffari'),
    (18, 'SC-1018', 'ACC-2024018', 27000.00, 'Digital Bank', 'Hossein Azimi'),
    (19, 'SC-1019', 'ACC-2024019', 158000.55, 'Capital Bank', 'Maryam Fathi'),
    (20, 'SC-1020', 'ACC-2024020', 9880.00, 'NextGen Bank', 'Iman Karimi');
