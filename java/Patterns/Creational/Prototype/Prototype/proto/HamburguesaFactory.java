package proto;

import java.util.ArrayList;
import java.util.List;

import proto.Hamburguesa.Carne;
import proto.Hamburguesa.Size;
import proto.Hamburguesa.Pan;
import proto.Hamburguesa.Extra;

public class HamburguesaFactory
{
    private Carne carne;
    private Size size;
    private Pan pan;
    private List<Extra> extras = new ArrayList<>();

    public Hamburguesa crea() {
        return new Hamburguesa(carne, size, pan, extras.toArray(new Extra[extras.size()]));
    }

    public static HamburguesaFactory from(Hamburguesa plantilla) {
        HamburguesaFactory factory = new HamburguesaFactory();
        factory.carne = plantilla.getCarne();
        factory.pan = plantilla.getPan();
        factory.size = plantilla.getSize();
        factory.extras.addAll(plantilla.getExtras());
        return factory;
    }

    public HamburguesaFactory setCarne(Carne _carne) {
        this.carne = _carne;
        return this;
    }

    public HamburguesaFactory setSize(Size _size) {
        this.size = _size;
        return this;
    }

    public HamburguesaFactory setPan(Pan _pan) {
        this.pan = _pan;
        return this;
    }

    public HamburguesaFactory addExtra(Extra _extra) {
        this.extras.add(_extra);
        return this;
    }

    public HamburguesaFactory removeExtra(Extra _extra) {
        this.extras.remove(_extra);
        return this;
    }

    // -- hamburguesas de la carta
    public static Hamburguesa royal() {
        return new Hamburguesa ( Carne.VACUNO, Size.GRANDE, Pan.NORMAL, Extra.CEBOLLA, Extra.QUESO);
    }
    
    public static Hamburguesa king() {
	return new Hamburguesa ( Carne.VACUNO, Size.EXTRA_GRANDE, Pan.NORMAL, Extra.CEBOLLA, Extra.HUEVO);
    }
    
    // public static Hamburguesa libre(Carne _carne) {
        // return new Hamburguesa (_ingredientes);
    // }
}