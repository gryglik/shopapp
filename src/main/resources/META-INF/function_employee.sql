-- obliczanie wynagrodzenia netto
-- jeśli pracownik przepracował powyżej 1 etatu (160h/miesięcznie) otrzymuje
-- za każdą nadgodzinę 150% swojej stawki godzinowej
-- dodatkowo każdy otrzymuje ekwiwalent na strój pracowniczy w wysokości 50 zł
-- od wypłaty miesięcznej odprowadzane są podatki i składki na ubezpieczenie:
-- w łącznej wysokości 22%

--

CREATE OR REPLACE FUNCTION calculate_net_income(p_emp_id NUMBER)
RETURN NUMBER
AS
  v_monthly_salary NUMBER;
  v_monthly_worked_hours NUMBER := 0;
  v_over_hours NUMBER := 0;
  v_hour_price NUMBER;
  v_net_income NUMBER;

  c_monthly_full_time_hours NUMBER := 160;
  c_clothing_bonus NUMBER := 50;
  c_tax_rate NUMBER := 0.22;
BEGIN
  SELECT salary
  INTO v_monthly_salary
  FROM EMPLOYEE_DATA
  WHERE employee_id = p_emp_id;

  SELECT NVL(SUM(HOURS), 0)
  INTO v_monthly_worked_hours
  FROM ASSIGNED_TASKS
  WHERE employee_id = p_emp_id;

  IF v_monthly_worked_hours > c_monthly_full_time_hours THEN
    v_over_hours := v_monthly_worked_hours - c_monthly_full_time_hours;
  END IF;

  v_hour_price := v_monthly_salary / c_monthly_full_time_hours;

  -- dochód brutto
  v_net_income := (v_hour_price * v_monthly_worked_hours) + (1.5 * v_hour_price * v_over_hours);

  -- odjęcie podatku
  v_net_income := v_net_income - (v_net_income * c_tax_rate);

  -- bonus odzieżowy
  v_net_income := v_net_income + c_clothing_bonus;

  RETURN ROUND(v_net_income, 2);
END;
/

DECLARE
  v_net_income NUMBER;
  v_hours NUMBER;
BEGIN
  v_net_income := calculate_net_income(1);
  SELECT SUM(HOURS) INTO v_hours FROM ASSIGNED_TASKS WHERE EMPLOYEE_ID = 1;
  dbms_output.put_line('Netto: ' || v_net_income || ' Przepracowane godziny: ' || v_hours);
END;
/

