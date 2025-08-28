package holderidiom;

public class Main {
    public static void main(String[] args) {
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        logger1.log("Usando el Logger con Holder Idiom.");
        logger2.log("Seguimos con la misma instancia.");

        System.out.println("¿logger1 y logger2 son iguales? " + (logger1 == logger2));
    }
}
