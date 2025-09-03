package cars;

class Body implements CarPart {
    @Override
    public void showDetails() {
        System.out.println("Carrocería de acero");
    }
}