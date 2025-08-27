
/**
 * Write a description of class FactoryRelacional here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class FactoryRelacional implements AbstractFactory
{
    @Override
    public RepositorioAlumnos createRepositorioAlumnos(){
        return new RepositorioAlumnosRelacional();
    }
    
    @Override
    public RepositorioCursos createRepositorioCursos(){
        return new RepositorioCursosRelacional();
    }
}