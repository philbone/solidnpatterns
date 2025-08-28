package syncro;


/**
 * Write a description of class Logger here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Logger
{
    private static Logger instance;
    
    private Logger() {
        System.out.println("Inicializando el Logger...");
    }
    
    public static synchronized Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }
    
    // public Logger getInstance() {
        // if (instance == null) {
            // instance = new Logger();
        // }
        // return instance;
    // }
    
    // Método de ejemplo
    public void log(String message) {
        System.out.println("[LOG] " + message);
    }
}