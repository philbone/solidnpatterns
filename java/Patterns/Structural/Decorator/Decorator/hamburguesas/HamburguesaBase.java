package hamburguesas;

public class HamburguesaBase implements Ingrediente
{
    public String descripcion(){
        return "Pan + carne";
    }
    
    public double precio(){
        return 5.00;
    }
}