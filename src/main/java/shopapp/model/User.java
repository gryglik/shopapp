package shopapp.model;

public class User {
  private String login;
  private String password;

  public User(String login, String password) {
    this.setLogin(login);
    this.setPassword(password);
  }

  public String getLogin() {
    return this.login;
  }
  public String getPassword() {
    return this.password;
  }

  public void setLogin(String newLogin) {
    this.login = newLogin;
  }
  public void setPassword(String newPassword) {
    this.password = newPassword;
  }
}
