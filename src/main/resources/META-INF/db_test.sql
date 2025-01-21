CREATE OR REPLACE FUNCTION CalculateOrderValue(p_order_id NUMBER) RETURN FLOAT IS
    v_total_value FLOAT := 0;
BEGIN
    SELECT SUM(oi.quantity * i.price)
    INTO v_total_value
    FROM order_items oi
    JOIN items i ON oi.item_id = i.id
    WHERE oi.order_id = p_order_id;

    RETURN v_total_value;
EXCEPTION
    WHEN NO_DATA_FOUND THEN
        RETURN 0;
END;
/

CREATE OR REPLACE PROCEDURE GetEmployeeTasks(
    p_employee_id NUMBER,
    p_start_date DATE,
    p_end_date DATE
) IS
    CURSOR task_cursor IS
        SELECT t.name, at.date_start, at.hours
        FROM assigned_tasks at
        JOIN tasks t ON at.task_id = t.id
        WHERE at.employee_id = p_employee_id
          AND at.date_start BETWEEN p_start_date AND p_end_date;
    v_task_name VARCHAR2(255);
    v_date_start DATE;
    v_hours NUMBER;
BEGIN
    OPEN task_cursor;
    LOOP
        FETCH task_cursor INTO v_task_name, v_date_start, v_hours;
        EXIT WHEN task_cursor%NOTFOUND;

        DBMS_OUTPUT.PUT_LINE('Zadanie: ' || v_task_name || ', Data: ' || v_date_start || ', Godziny: ' || v_hours);
    END LOOP;
    CLOSE task_cursor;
END;
/

CREATE OR REPLACE TRIGGER CheckWarehouseLimit
BEFORE INSERT OR UPDATE ON warehouse_items
FOR EACH ROW
DECLARE
    v_total_quantity NUMBER;
BEGIN
    SELECT SUM(quantity)
    INTO v_total_quantity
    FROM warehouse_items
    WHERE warehouse_id = :NEW.warehouse_id;

    IF v_total_quantity + :NEW.quantity > 1000 THEN
        RAISE_APPLICATION_ERROR(-20001, 'Limit magazynu przekroczony dla magazynu: ' || :NEW.warehouse_id);
    END IF;
END;
/

SELECT CALCULATEORDERVALUE(3) FROM dual;