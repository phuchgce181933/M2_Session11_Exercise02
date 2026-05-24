public abstract class Payment {

    protected double amount;

    public Payment(double amount) {
        this.amount = amount;
    }

    // Abstract method
    public abstract void pay();

    // Normal method
    public void printAmount() {
        System.out.println("Số tiền: " + amount);
    }
}