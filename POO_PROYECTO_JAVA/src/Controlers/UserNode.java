package Controlers;
import Models.User;


public class UserNode extends User{

    private UserNode nextUser;
    private UserNode previousUser;

    public UserNode(String userName, int userAge, int userPhone, String userPassword) {
        super(userName, userAge, userPhone, userPassword);
    }
    public User getUser() {
        return new User(getUserName(), getUserAge(), getUserPhone(), getUserPassword());
    }

    public void setNextUser(UserNode nextUser) {
        this.nextUser = nextUser;
    }

}