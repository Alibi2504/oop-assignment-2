import java.util.Objects;

public class Charity extends Entity {
    private String name;
    private String category;
    private double totalReceived;

    public Charity() {
        super();
    }

    public Charity(int id, String name, String category, double totalReceived) {
        super(id);
        this.name = name;
        this.category = category;
        this.totalReceived = totalReceived;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getTotalReceived() {
        return totalReceived;
    }

    public void setTotalReceived(double totalReceived) {
        this.totalReceived = totalReceived;
    }

    public void receive(double amount) {
        totalReceived = totalReceived + amount;
    }

    @Override
    public void printInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Charity{id=" + id + ", name='" + name + "', category='" + category + "', totalReceived=" + totalReceived + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Charity)) return false;
        Charity charity = (Charity) o;
        return id == charity.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}