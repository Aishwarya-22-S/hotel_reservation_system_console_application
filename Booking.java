class Booking extends BaseEntity {

    private int customerId;
    private int roomId;
    private int days;

    Booking(int id, int customerId, int roomId, int days) {
        super(id);
        this.customerId = customerId;
        this.roomId = roomId;
        this.days = days;
    }

    @Override
    public void display() {
        System.out.println("Booking ID: " + id);
        System.out.println("Customer ID: " + customerId);
        System.out.println("Room ID: " + roomId);
        System.out.println("Days: " + days);
    }
}