package correctway;


/**
 * Write a description of class UsuarioRepositorio here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class UsuarioRepositorio {
    public void guardar(Usuario usuario) {
        System.out.println("Guardando usuario "+ usuario.getNombre() +" en DB...");
        // JDBC, Hibernate, etc.
    }
}