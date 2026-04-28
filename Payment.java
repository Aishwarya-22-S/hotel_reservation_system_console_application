class Payment extends BaseEntity {

    private int bookingId;
    private double amount;
    private String paymentMethod;

    Payment(int id, int bookingId, double amount, String paymentMethod) {
        super(id);
        this.bookingId = bookingId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
    }

    @Override
    public void display() {
        System.out.println("Payment ID: " + id);
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Amount: " + amount);
        System.out.println("Method: " + paymentMethod);
    }
}