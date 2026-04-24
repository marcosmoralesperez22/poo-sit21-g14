package Models;

public class User {

    private String userName;
    private int userAge;
    private int userPhone;
    private String userPassword;

    public User(String userName, int userAge, int userPhone, String userPassword) {
        this.userName = userName;
        this.userAge = userAge;
        this.userPhone = userPhone;
        this.userPassword = userPassword;
    }


    public String getUserName() {
        return userName;
    }

    public int getUserAge() {
        return userAge;
    }

    public int getUserPhone() {
        return userPhone;
    }

    public String getUserPassword() {
        return userPassword;
    }
}
