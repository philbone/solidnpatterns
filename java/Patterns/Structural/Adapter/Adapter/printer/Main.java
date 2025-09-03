package printer;

public abstract class Main
{
    public static void main() {
        Printer printer = new PrinterAdapter(new OldPrinter());

        printer.print("Hola mundo con Adapter");
    }
}
