
/**
 * Write a description of class FactoryNoSQL here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class FactoryNoSQL implements AbstractFactory
{
    @Override
    public RepositorioAlumnos createRepositorioAlumnos(){
        return new RepositorioAlumnosNoSQL();
    }
    
    @Override
    public RepositorioCursos createRepositorioCursos(){
        return new RepositorioCursosNoSQL();
    }
}