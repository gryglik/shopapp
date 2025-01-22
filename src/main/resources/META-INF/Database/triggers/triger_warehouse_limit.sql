-- wyzwalacz pilnujący, aby limit magazynowy nie został przekroczony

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

-- Próba dodania elementu przekraczającego limit magazynu
BEGIN
    INSERT INTO warehouse_items (quantity, item_id, warehouse_id) VALUES (1001, 1, 1);
EXCEPTION
    WHEN OTHERS THEN
        DBMS_OUTPUT.PUT_LINE('Błąd: ' || SQLERRM);
END;
/

