package service;

import billing.Invoice;
import exception.InvalidPaymentException;

public class BillingService {
    public void processPayment(Invoice invoice, double amount) throws InvalidPaymentException {
        double total = invoice.calculateTotal();
        if (amount < total) {
            throw new InvalidPaymentException("Insufficient amount. Required: $" + total);
        }
        invoice.setPaid(true);
        System.out.println("Payment processed successfully for amount: $" + amount);
    }
}