public class PrintC implements Runnable{
    private final Printer printer;

    public PrintC(Printer printer) {
        this.printer = printer;
    }

    @Override
    public void run() {
        printer.printC();
    }
}
