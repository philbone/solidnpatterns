package simple;
/**
 * Write a description of class Main here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Main {
    public static void main(String[] args) {
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        logger1.log("Primera vez usando el logger.");
        logger2.log("Segunda vez usando el logger.");

        // Verificamos si son la misma instancia
        System.out.println("¿logger1 y logger2 son iguales? " + (logger1 == logger2));
    }
    
    public static void compara(Logger[] loggers) {
        
        Logger logger1 = loggers[0];
        Logger logger2 = loggers[1]; //Logger.getInstance();

        logger1.log("Primera vez usando el logger.");
        logger2.log("Segunda vez usando el logger.");

        // Verificamos si son la misma instancia
        System.out.println("¿logger1 y logger2 son iguales? " + (logger1 == logger2));
    }
}