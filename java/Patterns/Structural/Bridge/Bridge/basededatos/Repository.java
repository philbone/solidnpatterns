package basededatos;

public abstract class Repository
{
    protected DatabaseDriver driver;
    
    public Repository(DatabaseDriver driver) {
        this.driver = driver;
    }

    abstract void save(String data);
    abstract void delete(String id);
}