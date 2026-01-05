package service;

import databases.Database;

public class UserService {
    private Database database;

    public UserService(Database database) {
        this.database = database;
    }

    public void saveUser(String name) {
        System.out.println(name + " saved");
    }

}
