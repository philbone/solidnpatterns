package enums;

public class Main {
    public static void main(String[] args) {
        Logger logger1 = Logger.INSTANCE;
        Logger logger2 = Logger.INSTANCE;

        logger1.log("Usando el Logger implementado con enum.");
        logger2.log("Seguimos con la misma instancia.");

        System.out.println("¿logger1 y logger2 son iguales? " + (logger1 == logger2));
    }
}