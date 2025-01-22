-- liczy sumaryczną wartość przedmiotów w danym zamówieniu

CREATE OR REPLACE FUNCTION CalculateOrderValue(p_order_id NUMBER) RETURN FLOAT IS
    v_total_value FLOAT := 0;
BEGIN
    SELECT SUM(oi.quantity * i.price)
    INTO v_total_value
    FROM order_items oi
    JOIN items i ON oi.item_id = i.item_id
    WHERE oi.order_id = p_order_id;
    IF v_total_value IS NULL THEN
      v_total_value := 0;
    END IF;
    RETURN v_total_value;
EXCEPTION
    WHEN NO_DATA_FOUND THEN
        RETURN 0;
END;
/

SELECT CALCULATEORDERVALUE(1) FROM dual;