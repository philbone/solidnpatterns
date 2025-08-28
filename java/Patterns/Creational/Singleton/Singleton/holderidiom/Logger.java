package holderidiom;

public class Logger {
    // 1. Constructor privado para evitar instancias externas
    private Logger() {
        System.out.println("Inicializando el Logger...");
    }

    // 2. Clase estática interna que contiene la instancia única
    private static class Holder {
        private static final Logger INSTANCE = new Logger();
    }

    // 3. Punto global de acceso a la instancia
    public static Logger getInstance() {
        return Holder.INSTANCE;
    }

    // Método de ejemplo
    public void log(String message) {
        System.out.println("[LOG] " + message);
    }
}