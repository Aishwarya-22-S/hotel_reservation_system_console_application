class Service extends BaseEntity {

    private String serviceName;
    private double serviceCost;

    Service(int id, String serviceName, double serviceCost) {
        super(id);
        this.serviceName = serviceName;
        this.serviceCost = serviceCost;
    }

    @Override
    public void display() {
        System.out.println("Service ID: " + id);
        System.out.println("Service Name: " + serviceName);
        System.out.println("Cost: " + serviceCost);
    }
}