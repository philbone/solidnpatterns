package wrongway;


/**
 * Write a description of class Usuario here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Usuario
{
    private String nombre;
    private String email;
    
    public Usuario(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
    }
    
    // 1. Validación de email (lógica de negocio)
    public boolean esEmailValido() {
        System.out.println("Validando email "+ this.email);
        return email != null && email.contains("@");        
    }

    // 2. Persistencia en base de datos (lógica de acceso a datos)
    public void guardarEnBaseDeDatos() {
        System.out.println("Guardando usuario "+ this.nombre +" en DB...");
        // Código JDBC o Hibernate aquí...
    }

    // 3. Envío de email (lógica de comunicación)
    public void enviarEmailBienvenida() {
        System.out.println("Enviando email a " + email);
        // Código SMTP aquí...
    }
    
    // La clase tiene 3 responsabilidades:
    // validar el email, guardar cambios y enviar un mensaje de coreo
}