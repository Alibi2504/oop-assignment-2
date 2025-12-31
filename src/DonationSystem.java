import java.util.ArrayList;
import java.util.Comparator;

public class DonationSystem {
    private ArrayList<Donor> donors = new ArrayList<>();
    private ArrayList<Charity> charities = new ArrayList<>();
    private ArrayList<Donation> donations = new ArrayList<>();

    public void addDonor(Donor d) {
        donors.add(d);
    }

    public void addCharity(Charity c) {
        charities.add(c);
    }

    public void addDonation(Donation d) {
        donations.add(d);
    }

    public Donor findDonorById(int id) {
        for (int i = 0; i < donors.size(); i++) {
            if (donors.get(i).getId() == id) return donors.get(i);
        }
        return null;
    }

    public Charity findCharityByName(String name) {
        for (int i = 0; i < charities.size(); i++) {
            if (charities.get(i).getName().equalsIgnoreCase(name)) return charities.get(i);
        }
        return null;
    }

    public ArrayList<Donation> filterDonationsByMethod(String method) {
        ArrayList<Donation> res = new ArrayList<>();
        for (int i = 0; i < donations.size(); i++) {
            if (donations.get(i).getPaymentMethod().equalsIgnoreCase(method)) {
                res.add(donations.get(i));
            }
        }
        return res;
    }

    public ArrayList<Donation> filterDonationsMinAmount(double min) {
        ArrayList<Donation> res = new ArrayList<>();
        for (int i = 0; i < donations.size(); i++) {
            if (donations.get(i).getAmount() >= min) {
                res.add(donations.get(i));
            }
        }
        return res;
    }

    public void sortDonationsByAmountAsc() {
        donations.sort(Comparator.comparingDouble(Donation::getAmount));
    }

    public void sortCharitiesByReceivedDesc() {
        charities.sort((a, b) -> Double.compare(b.getTotalReceived(), a.getTotalReceived()));
    }

    public void printAllEntities() {
        ArrayList<Entity> all = new ArrayList<>();
        all.addAll(donors);
        all.addAll(charities);
        all.addAll(donations);

        for (int i = 0; i < all.size(); i++) {
            all.get(i).printInfo();
        }
    }

    public ArrayList<Donation> getDonations() {
        return donations;
    }

    public ArrayList<Charity> getCharities() {
        return charities;
    }
}