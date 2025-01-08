INSERT INTO employees (id, login, password) VALUES (default, 'user1', 'pass1');
INSERT INTO employees (id, login, password) VALUES (default, '1', '1');

INSERT INTO items (id, name, price, colour, length, width, height) VALUES (default, 'TEODORES Chair', 149, 'blue', 54.0, 46.0, 80.0);
INSERT INTO items (id, name, price, colour, length, width, height) VALUES (default, 'JANINGE Chair', 199, 'white', 46, 50, 76);

INSERT INTO addresses (id, street, city, zip_code) VALUES (1, 'Małżowa 5', 'Wrocław',  '09-876');

INSERT INTO warehouses (id, name, address_id) VALUES (1, 'Główny', '1');

INSERT INTO warehouse_items (id, quantity, item_id, warehouse_id) VALUES (1, 1, 1, 1);
INSERT INTO warehouse_items (id, quantity, item_id, warehouse_id) VALUES (2, 2, 2, 1);
