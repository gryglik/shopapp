-- Funkcja wylicza ile procent rzeczy jest w magazynie o danym id

CREATE or replace FUNCTION calculate_warehouse_share(w_id NUMBER)
RETURN NUMBER
AS
    v_all_items         NUMBER;
    v_items_warehouse   NUMBER;
    v_share             NUMBER;
BEGIN
    SELECT SUM(quantity) INTO v_all_items FROM warehouse_items;

    SELECT SUM(quantity) INTO v_items_warehouse
    FROM warehouse_items w WHERE w.warehouse_id = w_id;

    v_share := round(v_items_warehouse/v_all_items * 100, 2);

    RETURN v_share;
END;
/

DECLARE
    v_share             NUMBER;
    v_id                NUMBER:=1;
BEGIN
    WHILE v_id<3 LOOP
        v_share := calculate_warehouse_share(v_id);
        dbms_output.put_line('Magazyn o id '||v_id||' posiada '||v_share||' % wszystkich rzeczy');
        v_id := v_id + 1;
END LOOP;
END;