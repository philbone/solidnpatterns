package basededatos;

public class BridgeDatabaseDemo
{
    public static void main(String[] args) {
        Repository userRepoMySQL = new UserRepository(new MySQLDriver());
        Repository productRepoPostgres = new ProductRepository(new PostgreSQLDriver());

        userRepoMySQL.save("Juan Perez");
        productRepoPostgres.save("Laptop Dell XPS");
    }
}