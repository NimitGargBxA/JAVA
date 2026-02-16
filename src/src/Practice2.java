interface Payment {
    void PaymentType();
}

class UPI implements Payment {
    public void PaymentType(){
        System.out.println("Payment type: UPI");
    }
}

class Cash implements Payment {
    public void PaymentType(){
        System.out.println("Payment type: Cash");
    }
}

public class Practice2 {
     static void main(String[] args) {
        Payment p = new Cash();
        p.PaymentType();

        Payment p1 = new UPI();
        p1.PaymentType();
    }
}
