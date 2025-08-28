package protodos;

import java.util.List;
import java.util.Arrays;
import java.util.ArrayList;

public class Hamburguesa {
    public enum Carne { VACUNO, POLLO } 
    public enum Size { MEDIO, GRANDE, EXTRA_GRANDE }    
    public enum Pan { NORMAL, CON_SEMILLAS }
    public enum Extra { CEBOLLA, QUESO, MAYONESA, PEPINILLO, HUEVO }
    
    private final Carne CARNE;
    private final Size SIZE;
    private final Pan PAN;
    private final List<Extra> EXTRAS;
    
    public Hamburguesa(Carne _carne, Size _size, Pan _pan, Extra ... _extras) {
        this.CARNE = _carne;
        this.SIZE = _size;
        this.PAN = _pan;
        this.EXTRAS = new ArrayList<>(Arrays.asList(_extras));
    }
    
    // 🔑 Método personalizado de copia (Prototype)
    public Hamburguesa copiar() {
        return new Hamburguesa(this.CARNE, this.SIZE, this.PAN,
                this.EXTRAS.toArray(new Extra[0]));
    }

    // Getters
    public Carne getCarne() { return CARNE; }
    public Size getSize() { return SIZE; }
    public Pan getPan() { return PAN; }
    public List<Extra> getExtras() { return EXTRAS; }

    @Override
    public String toString() {
        return "Hamburguesa{" +
                "carne=" + CARNE +
                ", size=" + SIZE +
                ", pan=" + PAN +
                ", extras=" + EXTRAS +
                '}';
    }
}
