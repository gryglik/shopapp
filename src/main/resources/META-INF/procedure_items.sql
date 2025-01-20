// Procedura, która reprezentuje wszystkie rzeczy o danym kolorze
CREATE OR replace PROCEDURE items_representation(colour VARCHAR)
AS
    CURSOR cr IS SELECT * FROM items;
    v_item items%ROWTYPE;
BEGIN
    OPEN cr;
    LOOP
        EXIT WHEN cr%NOTFOUND;
        FETCH cr INTO v_item;
        IF v_item.colour = colour THEN
            dbms_output.put_line('Rzecz '||v_item.name|| ' kosztuję '||v_item.price||', a paczka ma objętość, która wynosi '||v_item.height*v_item.width*v_item.length||' cm3.');
        END IF;
    END LOOP;
    CLOSE cr;
END;
/

DECLARE
v_colour             VARCHAR(20):='white';
BEGIN
    items_representation(v_colour);
END;