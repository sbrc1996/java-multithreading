public class PrintB implements Runnable{
    private final Printer printer;

    public PrintB(Printer printer) {
        this.printer = printer;
    }

    @Override
    public void run() {
        printer.printB();
    }
}
