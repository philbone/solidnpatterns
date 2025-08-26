package correctway;


/**
 * Write a description of class ValidadorEmail here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class ValidadorEmail {
    public static boolean esValido(String email) {
        System.out.println("Validando correo "+ email );
        return email != null && email.contains("@");
    }
}