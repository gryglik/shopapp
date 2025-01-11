package shopapp.repository;

import shopapp.model.EmployeeCredentials;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class EmployeeCredentialsRepositoryTest {
  @Test
  public void findByUsernameBasic() {
    EmployeeCredentialsRepository employeeCredentialsRepository = new EmployeeCredentialsRepository();

    EmployeeCredentials employeeCredentials = employeeCredentialsRepository.findByUsername("1");

    assertTrue(employeeCredentials.getUsername().equals("1"));
    assertTrue(employeeCredentials.getPassword().equals("1"));

    assertTrue(employeeCredentials.getEmployee().getFirstName().equals("Jan"));
    assertTrue(employeeCredentials.getEmployee().getLastName().equals("Kowalski"));
  }
}
