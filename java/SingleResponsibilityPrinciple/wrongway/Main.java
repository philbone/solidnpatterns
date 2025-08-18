package wrongway;

public class Main {
    public static void main(String[] args) {
        Usuario usuario = new Usuario("Ana", "ana@ejemplo.com");

        // Validación
        if (usuario.esEmailValido()) {
            // Persistencia
            usuario.guardarEnBaseDeDatos();

            // Comunicación            
            usuario.enviarEmailBienvenida();
        }
    }
}
