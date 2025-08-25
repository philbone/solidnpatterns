package correctway;


/**
 * Write a description of class Main here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Main {
    public static void main(String[] args) {
        Usuario usuario = new Usuario("Felipe", "felipe@ejemplo.com");
        // Cada clase tiene una sola responsabilidad:
        
        // Validación
        if (ValidadorEmail.esValido(usuario.getEmail())) {
            // Persistencia
            UsuarioRepositorio repositorio = new UsuarioRepositorio();
            repositorio.guardar(usuario);

            // Comunicación
            EmailService emailService = new EmailService();
            emailService.enviarEmailBienvenida(usuario);
        }
    }
}