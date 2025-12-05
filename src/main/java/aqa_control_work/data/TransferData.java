package aqa_control_work.data;

public class TransferData {
    private String username;
    private String password;
    private String value;

    public TransferData(String username, String password, String value) {
        this.username = username;
        this.password = password;
        this.value = value;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getValue() { return value; }

}

