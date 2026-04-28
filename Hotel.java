class Hotel extends BaseEntity {

    private String hotelName;
    private String city;
    private int rating;

    Hotel(int id, String hotelName, String city, int rating) {
        super(id);
        this.hotelName = hotelName;
        this.city = city;
        this.rating = rating;
    }

    @Override
    public void display() {
        System.out.println("Hotel ID: " + id);
        System.out.println("Hotel Name: " + hotelName);
        System.out.println("City: " + city);
        System.out.println("Rating: " + rating);
    }
}