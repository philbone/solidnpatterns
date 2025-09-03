package basededatos;

public class PostgreSQLDriver implements DatabaseDriver
{
    @Override
    public void connect() {
        System.out.println("Conectando a PostgreSQL...");
    }

    @Override
    public void executeQuery(String query) {
        System.out.println("Ejecutando en PostgreSQL: " + query);
    }
}