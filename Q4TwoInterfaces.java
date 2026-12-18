/*
 * Make one class implement two interfaces, Printable and Scannable.
 */
interface Printable {
    void print();
}

interface Scannable {
    void scan();
}

class MultiFunctionPrinter implements Printable, Scannable {
    @Override
    public void print() {
        System.out.println("Printing a document.");
    }

    @Override
    public void scan() {
        System.out.println("Scanning a document.");
    }
}

public class Q4TwoInterfaces {
    public static void main(String[] args) {
        MultiFunctionPrinter device = new MultiFunctionPrinter();
        device.print();
        device.scan();
    }
}
