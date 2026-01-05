package databases;

public class Oracle implements Database{
    @Override
    public void connect() {
        System.out.println("Connected to Oracle");
    }

    @Override
    public void saveData(String data) {
        System.out.println(data + " saved to Oracle database");
    }
}
