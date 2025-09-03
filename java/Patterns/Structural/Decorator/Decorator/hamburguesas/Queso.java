package hamburguesas;

public class Queso extends IngredienteExtra
{
    public Queso(Ingrediente _ingrediente){
        super(_ingrediente);
    }
    
    @Override
    public String descripcion() {
        return ingrediente.descripcion() + " + Queso";
    }

    @Override
    public double precio() {
        return ingrediente.precio() + 1.50;
    }
}