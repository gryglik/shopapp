-- Wyświetl wszystkie zamówienia wraz z ich statusami i łączną wartością
select order_id, o.status, sum(i.price * oi.quantity) as total
from orders o join order_items oi using (order_id) join items i using (item_id)
group by order_id, o.status;

-- Wyświetl zawartość zamówienia o nr 1
select i.name, i.price, oi.quantity, i.price * oi.quantity as total
from order_items oi join items i using (item_id)
where order_id = 1;

-- Wyświetl dane klienta, który złożył zamówienie o nr 1
select c.first_name, c.last_name, c.email, c.phone_number
from clients c join orders o using (client_id)
where order_id = 1;

-- Wyświetl dane pracownika, który przyjął zamówienie o nr 1
select e.first_name, e.last_name, e.email, e.phone_number
from employees e join orders o using (employee_id)
where order_id = 1;

-- Wyświetl dane dostawy zamówienia o nr 1
select d.type, a.street, a.city, a.zip_code
from deliveries d join addresses a using (address_id)
join orders o using (delivery_id)
where order_id = 1;

-- Wyświetl, w których magazynach znajduje się produkt zawierający w nazwie "TEODORES"
select i.name, w.name, w.type, a.street, a.city, a.zip_code, wi.quantity
from warehouse_items wi join warehouses w using (warehouse_id)
join addresses a using (address_id)
join items i using (item_id)
where i.name like '%TEODORES%';

-- Wyświetl, jakie zadania zostały przypisane pracownikowi o nr 1
select t.name, at.date_start, at.start_hour, at.hours
from assigned_tasks at join tasks t using (task_id)
where employee_id = 1;

-- Wyświtl sumę zadań każdego typu przypisanych pracownikowi o nr 1 w poszczególnych miesiącach i latach
select t.name, extract(year from date_start) as year, extract(month from date_start) as month, sum(at.hours) as total_hours
from assigned_tasks at join tasks t using (task_id)
where employee_id = 1
group by t.name, extract(year from date_start), extract(month from date_start);