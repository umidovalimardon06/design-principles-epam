package databases;

public class Postgresql implements Database{
    @Override
    public void connect() {
        System.out.println("Connected to Postgresql");
    }

    @Override
    public void saveData(String data) {
        System.out.println(data + " saved to Postgresql");
    }
}
