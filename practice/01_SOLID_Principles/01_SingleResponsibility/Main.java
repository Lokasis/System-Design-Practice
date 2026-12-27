public class Main {
    public static void main(String[] args) {
        Invoice invoice = new Invoice(5.65);
        InvoicePrinter printer = new InvoicePrinter();
        InvoiceRepository repo = new InvoiceRepository();

        printer.print(invoice);
        repo.save(invoice);
    }
}

class Invoice {
    private double amount;

    public Invoice(double amt) {
        this.amount = amt;
    }

    public double calculateTotal() {
        return amount * 1.08;
    }
}

class InvoicePrinter {
    public void print(Invoice invoice) {
        System.out.println("Invoice amount: " + invoice.calculateTotal());
    }
}

class InvoiceRepository {
    public void save(Invoice invoice) {
        System.out.println("Saving into DB...");
    }
}
