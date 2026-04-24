package Controlers;

import Models.User;
import java.util.ArrayList;
import java.util.List;

public class UserList {
    private static UserNode head;
    private static List<UserNode> userList;

    public UserList() {
        this.head = null;
        this.userList = new ArrayList<>();
    }

    public static void addUser(UserNode newUserNode) {
        assert newUserNode != null : "New UserNode should not be null";

        newUserNode.setNextUser(head);
        head = newUserNode;
        userList.add(newUserNode);

    }

    public boolean checkUser(String userName, String userPassword) {
        assert userName != null : "UserName should not be null";
        assert userPassword != null : "UserPassword should not be null";
        for (UserNode userNode : userList) {
            User user = userNode.getUser();

            if (user.getUserName().equals(userName) && user.getUserPassword().equals(userPassword)) {

                return true;
            }
        }
        return false;
    }
}

