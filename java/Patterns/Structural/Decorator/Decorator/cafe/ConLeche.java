package cafe;

public class ConLeche implements Cafe
{
    private Cafe cafe;
    
    public ConLeche(Cafe _cafe) {
        this.cafe = _cafe;
    }
       
    @Override
    public String descripcion() {
        return cafe.descripcion() + " + leche";
    }
    
    @Override
    public int precio() {
        return cafe.precio() + 20;
    }
}