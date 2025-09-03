package hamburguesas;

public abstract class IngredienteExtra implements Ingrediente
{
    protected Ingrediente ingrediente;
    
    public IngredienteExtra(Ingrediente _ingrediente) {
        this.ingrediente = _ingrediente;
    }
    
    public String descripcion(){
        return ingrediente.descripcion();
    }
    
    public double precio(){
        return ingrediente.precio();
    }
}