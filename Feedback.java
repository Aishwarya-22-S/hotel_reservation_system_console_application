class Feedback extends BaseEntity {

    private int customerId;
    private String comments;

    Feedback(int id, int customerId, String comments) {
        super(id);
        this.customerId = customerId;
        this.comments = comments;
    }

    @Override
    public void display() {
        System.out.println("Feedback ID: " + id);
        System.out.println("Customer ID: " + customerId);
        System.out.println("Comments: " + comments);
    }
}