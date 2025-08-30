package banco; 

public interface IBancoNostrum {

    void movimiento (String cliente, int cantidad);
    
    Integer estado (String cliente);
}
