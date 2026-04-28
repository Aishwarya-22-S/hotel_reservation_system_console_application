import java.time.LocalDate;

abstract class BaseEntity {

    protected int id;
    protected LocalDate createdDate;

    BaseEntity(int id) {
        this.id = id;
        this.createdDate = LocalDate.now();
    }

    public abstract void display();
}