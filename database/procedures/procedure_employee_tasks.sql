-- wypisuje na ekran zadania podanego pracownika w danym zakresie czasowym

CREATE OR REPLACE PROCEDURE GetEmployeeTasks(
    p_employee_id NUMBER,
    p_start_date DATE,
    p_end_date DATE
) IS
    CURSOR task_cursor IS
        SELECT t.name, at.date_start, at.hours
        FROM assigned_tasks at
        JOIN tasks t ON at.task_id = t.task_id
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

DECLARE
    v_employee_id NUMBER := 1;
    v_start_date DATE := TO_DATE('2025-01-01', 'YYYY-MM-DD');
    v_end_date DATE := TO_DATE('2025-01-31', 'YYYY-MM-DD');
BEGIN
    GetEmployeeTasks(
        p_employee_id => v_employee_id,
        p_start_date => v_start_date,
        p_end_date => v_end_date
    );
END;
/
