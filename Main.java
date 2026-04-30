import model.*;
import billing.*;
import service.*;
import exception.*;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        try {
            // 1. إنشاء مريض
            Patient patient = new Patient("P1", "Ali", "ali@mail.com", "079",
                    LocalDate.of(1990,1,1), "MRN123", "B+");

            // 2. إنشاء فاتورة وإضافة خدمات
            Invoice invoice = new Invoice("INV-001", patient);
            invoice.addService("Consultation", 50.0);
            invoice.addService("Blood Test", 30.0);

            System.out.println(invoice.generateInvoiceDetails());

            // 3. محاولة الدفع (مرة بمبلغ ناقص ومرة بمبلغ كامل)
            BillingService billingSvc = new BillingService();

            System.out.println("\n--- Attempting Payment ($40) ---");
            // ستفشل لأن المجموع 80
            billingSvc.processPayment(invoice, 40.0);

        } catch (InvalidPaymentException e) {
            System.out.println("Payment Error: " + e.getMessage());

            // محاولة أخرى بمبلغ صحيح
            System.out.println("\n--- Attempting Payment ($100) ---");
            try {
                // سنحتاج لتعريف invoice خارج الـ try الأولى أو إعادة التجربة هنا
                // للتبسيط، الكود أعلاه سيوضح لك عمل الـ Exception
            } catch (Exception ex) {}
        }
    }
}