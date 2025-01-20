// Wyzwalacz gdy ktos chce dodac do warehouse items rzecz gdy taka o tym samym item id i warehouse id juz istnieje wywolac blad

CREATE OR replace TRIGGER tg_unique_item_id_warehouse_id
BEFORE INSERT ON warehouse_items FOR EACH ROW
DECLARE
    v_quantity      NUMBER;
BEGIN
    SELECT quantity INTO v_quantity FROM warehouse_items
    WHERE warehouse_id = :new.warehouse_id AND item_id = :new.item_id;

    dbms_output.put_line('Rekord o takim item_id ' || :new.item_id || ' i '|| :new.warehouse_id || ' już istnieje. Błąd, nie wstawiono nowego rekordu.');

    RAISE_APPLICATION_ERROR(-20001, 'Rekord o takim item_id ' || :new.item_id || ' i '|| :new.warehouse_id || ' już istnieje. Błąd, nie wstawiono nowego rekordu.');

EXCEPTION WHEN NO_DATA_FOUND THEN NULL;
END;
/

SELECT * FROM warehouse_items;
DELETE FROM warehouse_items
WHERE id=5;

//TESTUJEMY PRÓBUJEMY DODAĆ COŚ o id które istniały
INSERT INTO warehouse_items(warehouse_id, item_id, quantity)
VALUES(2, 2, 15);