package billing;

public interface Billable {
    double calculateTotal();
    String generateInvoiceDetails();
    boolean isPaid();
}