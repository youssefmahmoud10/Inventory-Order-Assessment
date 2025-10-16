CREATE TABLE inventory_item (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    item_code VARCHAR(255),
    stock_level INT
);

INSERT INTO inventory_item (item_code, stock_level) VALUES ('iPhone17', 10);
INSERT INTO inventory_item (item_code, stock_level) VALUES ('iPhone16', 100);
INSERT INTO inventory_item (item_code, stock_level) VALUES ('iPhone15', 150);