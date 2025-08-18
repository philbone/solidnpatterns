package correctway;


/**
 * Write a description of class Usuario here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Usuario {
    private String nombre;
    private String email;

    public Usuario(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
    }

    // Getters
    public String getEmail() { 
        return this.email; 
    }
    
    public String getNombre() { 
        return this.nombre; 
    }
}