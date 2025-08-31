package printer;

public abstract class Main
{
    public static void main(String[] args) {
        Printer printer = new PrinterAdapter(new OldPrinter());

        printer.print("Hola mundo con Adapter");
    }
}
