
/**
 * Write a description of class Main here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public abstract class Main
{
    // iyectamos la dependencia por parámetro
    public static void ejemplo1(AbstractFactory factory){        
        System.out.println(factory.createRepositorioAlumnos().listaAlumnos());
        System.out.println(factory.createRepositorioCursos().listaCursos());
    }
    
    // o podemos instanciar una fabrica dentro de la lógica de nuestro método
    public static void ejemplo2(){
        AbstractFactory factory1 = new FactoryNoSQL();        
        System.out.println(factory1.createRepositorioAlumnos().listaAlumnos());
        System.out.println(factory1.createRepositorioCursos().listaCursos());
        
        AbstractFactory factory2 = new FactoryRelacional();
        System.out.println(factory2.createRepositorioAlumnos().listaAlumnos());
        System.out.println(factory2.createRepositorioCursos().listaCursos());
    }
}