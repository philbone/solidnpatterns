package basededatos;

public class UserRepository extends Repository
{
    public UserRepository(DatabaseDriver driver) {
        super(driver);
    }
    
    @Override
    void save(String user) {
        driver.connect();
        driver.executeQuery("INSERT INTO users VALUES ('" + user + "')");
    }

    @Override
    void delete(String id) {
        driver.connect();
        driver.executeQuery("DELETE FROM users WHERE id = " + id);
    }
}