package shopapp.repository;

import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import shopapp.repository.EmployeeDataRepository;
import shopapp.model.EmployeeData;
import shopapp.model.Employee;
import shopapp.model.Address;

public class EmployeeDateRepositoryTest {
  @Test
  public void findByIdBasic() {
    EmployeeDataRepository edr = new EmployeeDataRepository();

    EmployeeRepository employeeRepository = new EmployeeRepository();
    Employee employee = employeeRepository.findById(1);

    EmployeeData employeeData = edr.findByEmployeeId(employee);

    Address address = new Address(1, "Małżowa 5", "Wrocław",  "09-876");

    assertEquals(employeeData.getSalary(), 5000);
    assertEquals(employeeData.getAddress(), address);
  }

}
