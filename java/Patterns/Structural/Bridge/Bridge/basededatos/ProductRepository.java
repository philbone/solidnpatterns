package basededatos;

public class ProductRepository extends Repository
{
    public ProductRepository(DatabaseDriver driver) {
        super(driver);
    }
    
    @Override
    void save(String _product) {
        driver.connect();
        driver.executeQuery("INSERT INTO products VALUES ('" + _product + "')");
    }

    @Override
    void delete(String id) {
        driver.connect();
        driver.executeQuery("DELETE FROM products WHERE id = " + id);
    }
}