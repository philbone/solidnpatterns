package basededatos;

public interface DatabaseDriver
{
    void connect();
    void executeQuery(String query);
}