class Staff extends BaseEntity {

    private String name;
    private String role;

    Staff(int id, String name, String role) {
        super(id);
        this.name = name;
        this.role = role;
    }

    @Override
    public void display() {
        System.out.println("Staff ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Role: " + role);
    }
}
