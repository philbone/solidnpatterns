
/**
 * Write a description of class Persona here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Persona
{
    private String nombre;
    private int edad;
    private String municipio;
    private String colegio;
    private String lugarTrabajo;
        
    private Persona(){}
    
    public static class Builder {
        private Persona persona;
        
        public Builder(String _nombre){
            persona = new Persona();
            persona.nombre = _nombre;
        }
        
        public Builder setMunicipio(String _municipio){
            persona.municipio = _municipio;
            return this;
        }
        
        public BuilderMayor setMayor(int edad){
            if(edad < 18) throw new IllegalArgumentException("es menor de edad: " + edad);
            persona.edad = edad;
            return new Persona.BuilderMayor(persona);
        }
        
        public BuilderMenor setMenor(int edad){
            if(edad >= 18) throw new IllegalArgumentException("es mayor de edad: " + edad);
            persona.edad = edad;
            return new Persona.BuilderMenor(persona);
        }
    }
    
    public static class BuilderMayor{
            private Persona persona; 
            
            private BuilderMayor(Persona _persona){
                this.persona = _persona;
            }
            
            public BuilderMayor setLugarTrabajo(String _lugarTrabajo){
                this.persona.lugarTrabajo = _lugarTrabajo;
                return this;
            }
            
            public Persona build(){
                return this.persona;
            }
        }
        
    public static class BuilderMenor{
            private Persona persona; 
            
            private BuilderMenor(Persona _persona){
                this.persona = _persona;
            }
            
            public BuilderMenor setColegio(String _colegio){
                this.persona.lugarTrabajo = _colegio;
                return this;
            }
            
            public Persona build(){
                return this.persona;
            }
        }
    
}