package basededatos;

public class MySQLDriver implements DatabaseDriver
{
    @Override
    public void connect() {
        System.out.println("Conectando a MySQL...");
    }

    @Override
    public void executeQuery(String query) {
        System.out.println("Ejecutando en MySQL: " + query);
    }
}