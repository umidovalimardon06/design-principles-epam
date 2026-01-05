import database.MySQLDatabase;
import service.UserService;

public class Application {
    public static void main(String[] args) {
        MySQLDatabase mySQLDatabase = new MySQLDatabase();
        UserService userService = new UserService(mySQLDatabase);

        userService.registerUser("Sam Altman");

    }
}
