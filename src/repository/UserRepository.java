package repository;

import model.User;

public class UserRepository {

    private User currentUser;

    public UserRepository() {
    }

    public void saveUser(User user) {
        this.currentUser = user;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public boolean hasUser() {
        return currentUser != null;
    }

    public void clearUser() {
        this.currentUser = null;
    }
}