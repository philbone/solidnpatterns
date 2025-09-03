package cafe;

public class ConCacao implements Cafe
{
    private Cafe cafe;
    
    public ConCacao(Cafe _cafe) {
        this.cafe = _cafe;
    }
    
    @Override
    public String descripcion() {
        return cafe.descripcion() + " + cacao";
    }
    
    @Override
    public int precio() {
        return cafe.precio() + 25;
    }
}