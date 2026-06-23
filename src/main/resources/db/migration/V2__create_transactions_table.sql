CREATE TABLE transactions (
                              id               BIGSERIAL PRIMARY KEY,
                              description      VARCHAR(255),
                              amount           NUMERIC(10, 2) NOT NULL,
                              category_id      BIGINT NOT NULL,
                              type             VARCHAR(10)  NOT NULL,
                              transaction_date DATE         NOT NULL DEFAULT CURRENT_DATE,
                              created_at       TIMESTAMP    NOT NULL DEFAULT NOW(),

                              CONSTRAINT fk_category
                                  FOREIGN KEY (category_id)
                                      REFERENCES categories(id)
);