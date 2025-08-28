package enums;

public enum Logger {
    INSTANCE; // la única instancia disponible

    // Método de ejemplo
    public void log(String message) {
        System.out.println("[LOG] " + message);
    }
}
