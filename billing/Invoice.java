package billing;

import model.Patient;
import java.util.HashMap;
import java.util.Map;

public class Invoice implements Billable {
    private final String invoiceId;
    private final Patient patient;
    private Map<String, Double> services = new HashMap<>(); // تخزين الخدمة وسعرها
    private boolean paid = false;

    public Invoice(String invoiceId, Patient patient) {
        this.invoiceId = invoiceId;
        this.patient = patient;
    }

    public void addService(String serviceName, double price) {
        services.put(serviceName, price);
    }

    @Override
    public double calculateTotal() {
        return services.values().stream().mapToDouble(Double::doubleValue).sum();
    }

    @Override
    public String generateInvoiceDetails() {
        StringBuilder sb = new StringBuilder();
        sb.append("--- Invoice Details ---\n");
        sb.append("Invoice ID: ").append(invoiceId).append("\n");
        sb.append("Patient: ").append(patient.getFullName()).append("\n");
        sb.append("Services:\n");
        services.forEach((name, price) -> sb.append("- ").append(name).append(": $").append(price).append("\n"));
        sb.append("Total Amount: $").append(calculateTotal()).append("\n");
        sb.append("Status: ").append(paid ? "PAID" : "UNPAID").append("\n");
        return sb.toString();
    }

    @Override
    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }
}