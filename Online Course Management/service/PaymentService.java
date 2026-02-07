import java.util.*;
public class PaymentService {
    private ArrayList<Payment> payments = new ArrayList<
    public void process(Payment p) { p.setStatus("SUCCESS"); payments.add(p); System.out.println("Payment success"); }
}
