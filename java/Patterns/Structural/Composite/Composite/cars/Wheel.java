package cars;

public class Wheel implements CarPart
{
    private String position;
    
    public Wheel(String _position) {
        this.position = _position;
    }
    
    @Override
    public void showDetails() {
         System.out.println("Rueda en posición: " + position);
    }
}