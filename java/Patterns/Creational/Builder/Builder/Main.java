
/**
 * Write a description of class Main here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Main
{
    public static void main(String[] args){
        // este código debe compilar
        Persona padre = new Persona.Builder("Felipe")
                .setMunicipio("San Bernardo")
                .setMayor(45)
                .setLugarTrabajo("Focused.cl")
                .build();
                
        Persona hijo = new Persona.Builder("Felipito")
                .setMenor(4)
                .setColegio("La Salle")
                .build();
                
        // este no debe compilar
        // no debería poder construir un adulto que va al colegio
        // Persona mal = new Persona.Builder("Fiaca")
                // .setMayor(27)
                // .setColegio("Jardín Dumby")
                // .build();
    }
}