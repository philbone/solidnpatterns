package correctway;


/**
 * Write a description of class EmailService here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class EmailService {
    public void enviarEmailBienvenida(Usuario usuario) {
        System.out.println("Enviando email a " + usuario.getEmail());
        // Lógica SMTP
    }
}