public class PrintA implements Runnable{
    private final Printer printer;

    public PrintA(Printer printer) {
        this.printer = printer;
    }

    @Override
    public void run() {
        printer.printA();
    }
}
