public class UberDriver extends Person {
    private String car;

    public UberDriver(String firstName, String lastName, String phoneNumber, String car) {
        super(firstName, lastName, phoneNumber);
        this.car = car;
    }

    public String getCar() {
        return car;
    }

    public void setCar(String car) {
        this.car = car;
    }

    public String toString() {
        return super.getFirstName() + " " + super.getLastName() + " - " + super.getPhoneNumber() + "Car: " + car;
    }
}
