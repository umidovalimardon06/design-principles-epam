package databases;

public interface Database {
    void connect();
    void saveData(String data);
}
