class GymMembership {
    protected String memberName;
    protected String membershipType; // e.g. "Standard", "Silver", "Gold"
    protected int duration; // in months

    // Constructor
    public GymMembership(String memberName, String membershipType, int duration) {
        this.memberName = memberName;
        this.membershipType = membershipType;
        this.duration = duration;
    }

    // Calculate membership fees based on type and duration
    public double calculateFees() {
        double monthlyFee;
        switch (membershipType.toLowerCase()) {
            case "gold":
                monthlyFee = 70.0;
                break;
            case "silver":
                monthlyFee = 50.0;
                break;
            default:
                monthlyFee = 30.0;
        }
        return monthlyFee * duration;
    }

    // Check for special offer
    public boolean hasSpecialOffer() {
        // Example: 12+ months, any type, gets a special offer
        return duration >= 12;
    }

    public void printDetails() {
        System.out.println("Member Name: " + memberName);
        System.out.println("Membership Type: " + membershipType);
        System.out.println("Duration: " + duration + " months");
        System.out.println("Total Fees: $" + String.format("%.2f", calculateFees()));
        System.out.println("Special Offer: " + (hasSpecialOffer() ? "Yes" : "No"));
    }
}

// Subclass - PremiumMembership
class PremiumMembership extends GymMembership {
    private boolean personalTrainerAvailable;
    private boolean spaAccess;

    public PremiumMembership(String memberName, int duration, boolean personalTrainerAvailable, boolean spaAccess) {
        super(memberName, "Premium", duration);
        this.personalTrainerAvailable = personalTrainerAvailable;
        this.spaAccess = spaAccess;
    }

    // Override to include premium features in fee calculation
    @Override
    public double calculateFees() {
        double baseFee = 100.0 * duration; // base premium monthly fee
        if (personalTrainerAvailable) baseFee += 40.0 * duration;
        if (spaAccess) baseFee += 20.0 * duration;
        return baseFee;
    }

    // Premium offer: if duration >= 6 months and both extras are true
    @Override
    public boolean hasSpecialOffer() {
        return duration >= 6 && personalTrainerAvailable && spaAccess;
    }

    @Override
    public void printDetails() {
        super.printDetails();
        System.out.println("Personal Trainer: " + (personalTrainerAvailable ? "Yes" : "No"));
        System.out.println("Spa Access: " + (spaAccess ? "Yes" : "No"));
    }
}

// Demo
public class GymMembershipDemo {
    public static void main(String[] args) {
        GymMembership gm1 = new GymMembership("Alice", "Gold", 14);
        gm1.printDetails();

        System.out.println();

        PremiumMembership pm1 = new PremiumMembership("Bob", 8, true, true);
        pm1.printDetails();

        System.out.println();

        PremiumMembership pm2 = new PremiumMembership("Charlie", 4, false, true);
        pm2.printDetails();
    }
}