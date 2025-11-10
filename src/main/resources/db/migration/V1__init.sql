CREATE TABLE orders (
                        id BIGSERIAL PRIMARY KEY,
                        customer_name VARCHAR(255) NOT NULL,
                        status VARCHAR(50) NOT NULL DEFAULT 'UNPROCESSED',
                        order_date TIMESTAMP WITHOUT TIME ZONE NOT NULL DEFAULT NOW()
);

CREATE TABLE order_lines (
                             id BIGSERIAL PRIMARY KEY,
                             order_id BIGINT NOT NULL REFERENCES orders(id) ON DELETE CASCADE,
                             product_id VARCHAR(64) NOT NULL,
                             quantity INTEGER NOT NULL,
                             price NUMERIC(12,2) NOT NULL
);

CREATE INDEX idx_orders_status ON orders(status);