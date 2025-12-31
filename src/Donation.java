import java.util.Objects;

public class Donation extends Entity {
    private double amount;
    private String paymentMethod;
    private Donor donor;
    private Charity charity;

    public Donation() {
        super();
    }

    public Donation(int id, double amount, String paymentMethod, Donor donor, Charity charity) {
        super(id);
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.donor = donor;
        this.charity = charity;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public Donor getDonor() {
        return donor;
    }

    public void setDonor(Donor donor) {
        this.donor = donor;
    }

    public Charity getCharity() {
        return charity;
    }

    public void setCharity(Charity charity) {
        this.charity = charity;
    }

    public boolean process() {
        return process(this.amount);
    }

    public boolean process(double customAmount) {
        if (donor == null || charity == null) return false;
        if (customAmount <= 0) return false;

        if (donor.canDonate(customAmount)) {
            donor.withdraw(customAmount);
            charity.receive(customAmount);
            return true;
        }
        return false;
    }

    @Override
    public void printInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        String donorName = (donor == null) ? "null" : donor.getFullName();
        String charityName = (charity == null) ? "null" : charity.getName();
        return "Donation{id=" + id + ", amount=" + amount + ", paymentMethod='" + paymentMethod + "', donor='" + donorName + "', charity='" + charityName + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Donation)) return false;
        Donation donation = (Donation) o;
        return id == donation.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}