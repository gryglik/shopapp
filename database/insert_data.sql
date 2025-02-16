ALTER SESSION SET nls_date_format = "YYYY-MM-DD";

INSERT INTO positions (position_id, name, min_salary, max_salary) VALUES (default, 'Menadzer', 10000, 25000);
INSERT INTO positions (position_id, name, min_salary, max_salary) VALUES (default, 'Sprzedawca', 4000, 6000);
INSERT INTO positions (position_id, name, min_salary, max_salary) VALUES (default, 'Magazynier', 7000, 9000);
INSERT INTO positions (position_id, name, min_salary, max_salary) VALUES (default, 'Obsluga sklepu', 5000, 7000);

INSERT INTO addresses (address_id, street, city, zip_code) VALUES (default, 'Malzowa 5', 'Wroclaw',  '09-876');
INSERT INTO addresses (address_id, street, city, zip_code) VALUES (default, 'Kwiatowa 7', 'Wrocław',  '09-876');
INSERT INTO addresses (address_id, street, city, zip_code) VALUES (default, 'Piękna 11A', 'Katowice',  '03-570');
INSERT INTO addresses (address_id, street, city, zip_code) VALUES (default, 'Aleje Jerozolimskie 999', 'Warszawa',  '02-222');

INSERT INTO employees (employee_id, first_name, last_name, email, phone_number, salary, address_id, position_id) VALUES (default, 'Jan', 'Kowalski', 'jan.kowalski@example.com', '123456789', 14000, 1, 1);
INSERT INTO employees (employee_id, first_name, last_name, email, phone_number, salary, address_id, position_id) VALUES (default, 'Edyta', 'Nowakowska', 'edyta.nowakowska@example.com', '987654321', 5000, 2,2);
INSERT INTO employees (employee_id, first_name, last_name, email, phone_number, salary, address_id, position_id) VALUES (default, 'Anna', 'Malinowska', 'anna.malinowska@example.com', '987654321', 8000, 3,3);
INSERT INTO employees (employee_id, first_name, last_name, email, phone_number, salary, address_id, position_id) VALUES (default, 'Jacek', 'Lipinski', 'jacek.lipinski@example.com', '987654321', 6000, 4,4);

INSERT INTO employee_credentials (employee_credentials_id, username, password, employee_id) VALUES (default, '1', '1', 1);
INSERT INTO employee_credentials (employee_credentials_id, username, password, employee_id) VALUES (default, '2', '2', 2);
INSERT INTO employee_credentials (employee_credentials_id, username, password, employee_id) VALUES (default, '3', '3', 3);
INSERT INTO employee_credentials (employee_credentials_id, username, password, employee_id) VALUES (default, '4', '4', 4);

INSERT INTO items (item_id, name, price, colour, length, width, height, image) VALUES (default, 'TEODORES Chair', 149, 'blue', 54.0, 46.0, 80.0, 'teodores_blue.jpeg');
INSERT INTO items (item_id, name, price, colour, length, width, height, image) VALUES (default, 'JANINGE Chair', 199, 'white', 46, 50, 76, 'janinge_white.jpeg');
INSERT INTO items (item_id, name, price, colour, length, width, height, image) VALUES (default, 'OSTANO Chair', 89, 'green', 46, 45, 76, 'ostano_chair_deep_green.jpeg');

INSERT INTO deliveries (delivery_id, type, address_id) VALUES (default, 0, 1);
INSERT INTO deliveries (delivery_id, type, address_id) VALUES (default, 1, 2);

INSERT INTO clients (client_id, first_name, last_name, email, phone_number) VALUES (default, 'Adam', 'Nowak', 'a.nowak@example.com', '123456789');
INSERT INTO clients (client_id, first_name, last_name, email, phone_number) VALUES (default, 'Barbara', 'Nowakowska', 'b.nowakowska@example.com', '9876654321');

INSERT INTO orders (order_id, status, order_date, employee_id, delivery_id, client_id) VALUES (default, default, '2025-01-16', 1, 1, 1);
INSERT INTO orders (order_id, status, order_date, employee_id, delivery_id, client_id) VALUES (default, default, '2025-01-16', 1, 2, 2);

INSERT INTO order_items (order_item_id, quantity, item_id, order_id) VALUES (default, 2, 1, 1);
INSERT INTO order_items (order_item_id, quantity, item_id, order_id) VALUES (default, 1, 2, 1);
INSERT INTO order_items (order_item_id, quantity, item_id, order_id) VALUES (default, 3, 3, 1);

INSERT INTO order_items (order_item_id, quantity, item_id, order_id) VALUES (default, 1, 1, 2);
INSERT INTO order_items (order_item_id, quantity, item_id, order_id) VALUES (default, 1, 2, 2);
INSERT INTO order_items (order_item_id, quantity, item_id, order_id) VALUES (default, 1, 3, 2);

INSERT INTO warehouses (warehouse_id, name, type, address_id) VALUES (default, 'Główny', 1, 1);
INSERT INTO warehouses (warehouse_id, name, type, address_id) VALUES (default, 'Sklep', 0, 2);

INSERT INTO warehouse_items (warehouse_item_id, quantity, item_id, warehouse_id) VALUES (default, 1, 1, 1);
INSERT INTO warehouse_items (warehouse_item_id, quantity, item_id, warehouse_id) VALUES (default, 2, 2, 1);
INSERT INTO warehouse_items (warehouse_item_id, quantity, item_id, warehouse_id) VALUES (default, 8, 1, 2);
INSERT INTO warehouse_items (warehouse_item_id, quantity, item_id, warehouse_id) VALUES (default, 7, 2, 2);

INSERT INTO tasks (task_id, name) VALUES (default, 'A');
INSERT INTO tasks (task_id, name) VALUES (default, 'B');
INSERT INTO tasks (task_id, name) VALUES (default, 'C');
INSERT INTO tasks (task_id, name) VALUES (default, 'D');

INSERT INTO assigned_tasks (assigned_task_id, employee_id, task_id, date_start, start_hour, hours) VALUES (default, 1, 1, '2025-01-01', 8, 10);
INSERT INTO assigned_tasks (assigned_task_id, employee_id, task_id, date_start, start_hour, hours) VALUES (default, 1, 2, '2025-01-02', 8, 8);
INSERT INTO assigned_tasks (assigned_task_id, employee_id, task_id, date_start, start_hour, hours) VALUES (default, 1, 3, '2025-01-03', 9, 7);
INSERT INTO assigned_tasks (assigned_task_id, employee_id, task_id, date_start, start_hour, hours) VALUES (default, 1, 4, '2025-01-04', 8, 6);
INSERT INTO assigned_tasks (assigned_task_id, employee_id, task_id, date_start, start_hour, hours) VALUES (default, 1, 1, '2025-01-05', 8, 10);
INSERT INTO assigned_tasks (assigned_task_id, employee_id, task_id, date_start, start_hour, hours) VALUES (default, 1, 2, '2025-01-06', 8, 8);
INSERT INTO assigned_tasks (assigned_task_id, employee_id, task_id, date_start, start_hour, hours) VALUES (default, 1, 3, '2025-01-07', 8, 6);
INSERT INTO assigned_tasks (assigned_task_id, employee_id, task_id, date_start, start_hour, hours) VALUES (default, 1, 4, '2025-01-08', 7, 7);
INSERT INTO assigned_tasks (assigned_task_id, employee_id, task_id, date_start, start_hour, hours) VALUES (default, 1, 1, '2025-01-09', 8, 10);
INSERT INTO assigned_tasks (assigned_task_id, employee_id, task_id, date_start, start_hour, hours) VALUES (default, 1, 2, '2025-01-10', 8, 8);
INSERT INTO assigned_tasks (assigned_task_id, employee_id, task_id, date_start, start_hour, hours) VALUES (default, 1, 3, '2025-01-11', 8, 7);
INSERT INTO assigned_tasks (assigned_task_id, employee_id, task_id, date_start, start_hour, hours) VALUES (default, 1, 4, '2025-01-12', 8, 6);
INSERT INTO assigned_tasks (assigned_task_id, employee_id, task_id, date_start, start_hour, hours) VALUES (default, 1, 1, '2025-01-13', 8, 10);
INSERT INTO assigned_tasks (assigned_task_id, employee_id, task_id, date_start, start_hour, hours) VALUES (default, 1, 2, '2025-01-14', 8, 8);
INSERT INTO assigned_tasks (assigned_task_id, employee_id, task_id, date_start, start_hour, hours) VALUES (default, 1, 3, '2025-01-15', 8, 7);
INSERT INTO assigned_tasks (assigned_task_id, employee_id, task_id, date_start, start_hour, hours) VALUES (default, 1, 4, '2025-01-16', 8, 6);
INSERT INTO assigned_tasks (assigned_task_id, employee_id, task_id, date_start, start_hour, hours) VALUES (default, 1, 1, '2025-01-17', 8, 10);
INSERT INTO assigned_tasks (assigned_task_id, employee_id, task_id, date_start, start_hour, hours) VALUES (default, 1, 2, '2025-01-18', 8, 8);
INSERT INTO assigned_tasks (assigned_task_id, employee_id, task_id, date_start, start_hour, hours) VALUES (default, 1, 3, '2025-01-19', 8, 7);
INSERT INTO assigned_tasks (assigned_task_id, employee_id, task_id, date_start, start_hour, hours) VALUES (default, 1, 4, '2025-01-20', 8, 6);
INSERT INTO assigned_tasks (assigned_task_id, employee_id, task_id, date_start, start_hour, hours) VALUES (default, 1, 4, '2025-01-22', 10, 4);

INSERT INTO assigned_tasks (assigned_task_id, employee_id, task_id, date_start, start_hour, hours) VALUES (default, 2, 2, '2025-01-16', 14, 2);
INSERT INTO assigned_tasks (assigned_task_id, employee_id, task_id, date_start, start_hour, hours) VALUES (default, 2, 2, '2025-01-16', 16, 2);
INSERT INTO assigned_tasks (assigned_task_id, employee_id, task_id, date_start, start_hour, hours) VALUES (default, 2, 3, '2025-01-17', 8, 3);

INSERT INTO assigned_tasks (assigned_task_id, employee_id, task_id, date_start, start_hour, hours) VALUES (default, 3, 4, '2025-01-16', 14, 2);
INSERT INTO assigned_tasks (assigned_task_id, employee_id, task_id, date_start, start_hour, hours) VALUES (default, 3, 3, '2025-01-18', 8, 3);
INSERT INTO assigned_tasks (assigned_task_id, employee_id, task_id, date_start, start_hour, hours) VALUES (default, 3, 1, '2025-01-20', 8, 3);

commit;