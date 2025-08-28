package proto;

import java.util.List;
import java.util.Arrays;

public class Hamburguesa
{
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
        this.EXTRAS = Arrays.asList(_extras);
    }
    
    public Carne getCarne() {
	return CARNE;
    }

    public Size getSize() {
	return SIZE;
    }

    public Pan getPan() {
	return PAN;
    }

    public List<Extra> getExtras() {
	return EXTRAS;
    }
}
