import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Donor d1 = new Donor(1, "Kanat S.", "arman@mail.com", 50000);
        Donor d2 = new Donor(2, "Aruzhan K.", "aruzhan@mail.com", 8000);

        Charity c1 = new Charity(101, "Food Help KZ", "Food", 0);
        Charity c2 = new Charity(102, "Education Fund", "Education", 0);

        Donation don1 = new Donation(1001, 12000, "Card", d1, c1);
        Donation don2 = new Donation(1002, 15000, "Kaspi", d2, c2);

        DonationSystem sys = new DonationSystem();
        sys.addDonor(d1);
        sys.addDonor(d2);
        sys.addCharity(c1);
        sys.addCharity(c2);
        sys.addDonation(don1);
        sys.addDonation(don2);

        System.out.println("=== POLYMORPHISM (printInfo overriding) ===");
        sys.printAllEntities();

        System.out.println("\n=== PROCESS DONATIONS ===");
        System.out.println("don1 success: " + don1.process());
        System.out.println("don2 success: " + don2.process());

        System.out.println("\n=== OVERLOADING DEMO ===");
        System.out.println("don1 custom 5000 success: " + don1.process(5000));

        System.out.println("\n=== SEARCH DEMO ===");
        Donor found = sys.findDonorById(2);
        System.out.println(found);

        System.out.println("\n=== FILTER DEMO (method=Kaspi) ===");
        ArrayList<Donation> kaspi = sys.filterDonationsByMethod("Kaspi");
        for (int i = 0; i < kaspi.size(); i++) {
            System.out.println(kaspi.get(i));
        }

        System.out.println("\n=== SORT DEMO (donations by amount asc) ===");
        sys.sortDonationsByAmountAsc();
        for (int i = 0; i < sys.getDonations().size(); i++) {
            System.out.println(sys.getDonations().get(i));
        }

        System.out.println("\n=== SORT DEMO (charities by received desc) ===");
        sys.sortCharitiesByReceivedDesc();
        for (int i = 0; i < sys.getCharities().size(); i++) {
            System.out.println(sys.getCharities().get(i));
        }
    }
}