package aqa_control_work.data;

public class NewAccountData {
    private String username;
    private String password;

    public NewAccountData(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
}
