class Room extends BaseEntity {

    private String roomType;
    private double price;
    private boolean available;

    Room(int id, String roomType, double price) {
        super(id);
        this.roomType = roomType;
        this.price = price;
        this.available = true;
    }

    @Override
    public void display() {
        System.out.println("Room ID: " + id);
        System.out.println("Room Type: " + roomType);
        System.out.println("Price: " + price);
        System.out.println("Available: " + available);
    }
}