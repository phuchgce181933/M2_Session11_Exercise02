//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Payment[] payments = {
                new CashPayment(100000),
                new CreditCardPayment(250000),
                new EWalletPayment(500000)
        };

        for (Payment payment : payments) {

            payment.printAmount();
            payment.pay();

            // Kiểm tra có hỗ trợ hoàn tiền không
            if (payment instanceof Refundable) {

                Refundable refundable = (Refundable) payment;
                refundable.refund();
            }

            System.out.println("-------------------");
        }
    }
}