INSERT INTO employees (employee_id, first_name, last_name, email, phone_number) VALUES (default, 'Jan', 'Kowalski', 'jan.kowalski@example.com', '123456789');
INSERT INTO employees (employee_id, first_name, last_name, email, phone_number) VALUES (default, 'Edyta', 'Nowakowska', 'edyta.nowakowska@example.com', '987654321');

INSERT INTO employee_credentials (employee_credentials_id, username, password, employee_id) VALUES (default, 'user1', 'pass1', 1);

INSERT INTO items (id, name, price, colour, length, width, height) VALUES (default, 'TEODORES Chair', 149, 'blue', 54.0, 46.0, 80.0);
INSERT INTO items (id, name, price, colour, length, width, height) VALUES (default, 'JANINGE Chair', 199, 'white', 46, 50, 76);

INSERT INTO warehouse_items (id, quantity, item_id) VALUES (default, 1, 1);
INSERT INTO warehouse_items (id, quantity, item_id) VALUES (default, 2, 2);

INSERT INTO orders (order_id, employee_id) VALUES (default, 1);
INSERT INTO orders (order_id, employee_id) VALUES (default, 1);