import databases.Database;
import databases.Oracle;
import databases.Postgresql;
import service.UserService;

public class Application {
    public static void main(String[] args) {

        Database database = new Oracle();
        UserService userService = new UserService(database);
        userService.saveUser("Sam Altman");


        Database database2 = new Postgresql();
        UserService userService2 = new UserService(database);
        userService2.saveUser("Alex Frid");


    }
}
