public class Student extends Person{
    private int grade;

    public Student(String firstName, String lastName, String phoneNumber, int grade) {
        super(firstName, lastName, phoneNumber);
        this.grade = grade;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    @Override
    public String toString() {
        return super.getFirstName() + " " + super.getLastName() + " - " + super.getPhoneNumber() + "Grade: " + grade;
    }
}
