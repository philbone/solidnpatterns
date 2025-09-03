package cars;

import java.util.ArrayList;
import java.util.List;

public class Car implements CarPart
{
    private Engine engine;
    private Body body;
    private List<Wheel> wheels = new ArrayList<>();
    
    public Car() {
        // El coche se crea con TODAS sus partes
        this.engine = new Engine();
        this.body = new Body();
        wheels.add(new Wheel("delantera izquierda"));
        wheels.add(new Wheel("delantera derecha"));
        wheels.add(new Wheel("trasera izquierda"));
        wheels.add(new Wheel("trasera derecha"));
    }

    @Override
    public void showDetails() {
        System.out.println("🚗 Coche compuesto por:");
        engine.showDetails();
        body.showDetails();
        for (Wheel wheel : wheels) {
            wheel.showDetails();
        }
    }
    
}