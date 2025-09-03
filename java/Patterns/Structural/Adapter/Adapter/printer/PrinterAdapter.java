package printer;

public class PrinterAdapter implements Printer
{
    private OldPrinter oldPrinter;

    public PrinterAdapter(OldPrinter oldPrinter) {
        this.oldPrinter = oldPrinter;
    }

    @Override
    public void print(String message) {
        // Adaptamos la llamada al método esperado
        oldPrinter.printUpperCase(message);
    }
}
