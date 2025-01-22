-- wyzwalacz, który przed dodaniem nowego taska przeliczy ilość godzin
-- przypisanych w tym miesiącu (nie może przekraczać 200)

CREATE OR REPLACE TRIGGER trg_before_insert_task
BEFORE INSERT ON assigned_tasks
FOR EACH ROW
DECLARE
    v_total_hours NUMBER;
BEGIN
    SELECT SUM(hours)
    INTO v_total_hours
    FROM assigned_tasks
    WHERE employee_id = :NEW.employee_id
    AND EXTRACT(MONTH FROM date_start) = EXTRACT(MONTH FROM :NEW.date_start)
    AND EXTRACT(YEAR FROM date_start) = EXTRACT(YEAR FROM :NEW.date_start);

    IF v_total_hours + :NEW.hours > 200 THEN
        RAISE_APPLICATION_ERROR(-20001, 'Przekroczono maksymalną liczbę godzin w miesiącu!');
    END IF;
END;
/

-- pracownik o id 1 ma w styczniu przepracowane 190h
INSERT INTO assigned_tasks (assigned_task_id, employee_id, task_id, date_start, start_hour, hours) VALUES
(default, 3, 1, SYSDATE, 8, 11);
