
import java.util.ArrayList;

class Payment {
    protected double amount;

    Payment(double amount) {
        this.amount = amount;
    }

    public void processPayment() {
        System.out.println("Generic payment");
    }
}

class UpiPayment extends Payment {
    UpiPayment(double amount) {
        super(amount);
    }

    @Override
    public void processPayment() {
        System.out.println("Processing UPI payment of amount: " + amount);
    }
}

class CardPayment extends Payment {
    CardPayment(double amount) {
        super(amount);
    }

    @Override
    public void processPayment() {
        // TODO
        System.out.println("Processing Card payment of amount: " + amount);
    }
}

class CashPayment extends Payment {
    CashPayment(double amount) {
        super(amount);
    }

    @Override
    public void processPayment() {
        // TODO
        System.out.println("Processing Cash payment of amount: " + amount);
    }
}

class PaymentService {
    // TODO: Implement processPayments()

    void processPayments(ArrayList<Payment> payments) {
        for (Payment payment : payments) {
            payment.processPayment();
        }
    }
}
class NetBankingPayment extends Payment{
    NetBankingPayment(double amount) {
        super(amount);
    }

    @Override
    public void processPayment() {
        System.out.println("Processing Net Banking payment of amount: " + amount);
    }


}

public class Main {
    public static void main(String[] args) {
        ArrayList<Payment> payments = new ArrayList<>();

        // TODO: Add three payment objects
        payments.add(new UpiPayment(1000.0));
        payments.add(new CardPayment(2500.0));
        payments.add(new CashPayment(500.0));

        // TODO: Create PaymentService and process payments
        PaymentService service = new PaymentService();
        service.processPayments(payments);
    }
}
  