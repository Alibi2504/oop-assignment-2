import java.util.Objects;

public class Donor extends Entity {

    private String fullName;
    private String email;
    private double balance;

    public Donor() {
        super();
        this.balance = 0;
    }

    public Donor(int id, String fullName, String email, double balance) {
        super(id);
        this.fullName = fullName;
        this.email = email;
        this.balance = balance >= 0 ? balance : 0;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        }
    }

    public boolean canDonate(double amount) {
        return amount > 0 && balance >= amount;
    }

    public boolean withdraw(double amount) {
        if (canDonate(amount)) {
            balance -= amount;
            return true;
        }
        return false;
    }

    @Override
    public void printInfo() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Donor{id=" + id +
                ", fullName='" + fullName + '\'' +
                ", email='" + email + '\'' +
                ", balance=" + balance +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Donor)) return false;
        Donor donor = (Donor) o;
        return id == donor.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
