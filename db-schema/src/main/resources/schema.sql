-- Table: borrower
CREATE TABLE IF NOT EXISTS borrower (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE
);

-- Table: book
CREATE TABLE IF NOT EXISTS book (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    status VARCHAR(50) NOT NULL,
    borrower_id BIGINT,
    CONSTRAINT fk_borrower FOREIGN KEY (borrower_id) REFERENCES borrower(id)
);
