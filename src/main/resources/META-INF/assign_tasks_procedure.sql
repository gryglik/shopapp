-- procedura która wszystkim pracownikom przypisze losowe zadania w ciągu dnia.
--
CREATE OR REPLACE PROCEDURE proc_assign_tasks_for_employees(p_date DATE)
AS
    CURSOR emp_cursor IS
        SELECT employee_id FROM employees;

    v_employee_id NUMBER;
    v_task_id NUMBER;
    v_task_hours NUMBER;
    v_start_hour NUMBER;

    c_num_of_tasks NUMBER := 4;

BEGIN
    OPEN emp_cursor;
    LOOP
        FETCH emp_cursor INTO v_employee_id;
        EXIT WHEN emp_cursor%NOTFOUND;

        -- Losowanie zadania, godzin i godziny rozpoczęcia
        v_task_id := FLOOR(DBMS_RANDOM.VALUE * c_num_of_tasks) + 1;
        v_task_hours := FLOOR(DBMS_RANDOM.VALUE * 9) + 1;
        v_start_hour := FLOOR(DBMS_RANDOM.VALUE * 14) + 6;

        INSERT INTO assigned_tasks (employee_id, task_id, date_start, start_hour, hours)
        VALUES (v_employee_id, v_task_id, p_date, v_start_hour, v_task_hours);

        DBMS_OUTPUT.PUT_LINE(
            'Employee: ' || v_employee_id || ' Task: ' || v_task_id ||
            ', Date: ' || p_date ||
            ', Start Hour: ' || v_start_hour || ' Hours: ' || v_task_hours
        );
    END LOOP;
    CLOSE emp_cursor;

    COMMIT;
END;
/


BEGIN
  proc_assign_tasks_for_employees(SYSDATE+10);
END;
/

SELECT * FROM ASSIGNED_TASKS;