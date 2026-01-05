package service;

import database.MySQLDatabase;

public class UserService {
    private MySQLDatabase mySQLDatabase;

    public UserService(MySQLDatabase mySQLDatabase) {
        this.mySQLDatabase = mySQLDatabase;
    }

    public void registerUser(String name) {
        mySQLDatabase.connect();
        mySQLDatabase.saveData(name);
    }

}
