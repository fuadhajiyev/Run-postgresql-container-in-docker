DROP TABLE IF EXISTS cards;

CREATE TABLE cards (
                       id SERIAL PRIMARY KEY,
                       card_number VARCHAR(16) NOT NULL,
                       balance NUMERIC(15, 2) DEFAULT 0.0,
                       expiry_date DATE NOT NULL,
                       blocked BOOLEAN DEFAULT FALSE
);