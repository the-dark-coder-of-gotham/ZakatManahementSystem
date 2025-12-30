package ZakatManagementSystem;

class Donation {
    int donation_id;
    int donor_id;
    double donation_Amount;
    //Function that just needs the amount to donate
    //void anonymousOnlineDonation()

    public Donation(int donation_id, int donor_id, double donation_Amount) {
        this.donation_id = donation_id;
        this.donor_id = donor_id;
        this.donation_Amount = donation_Amount;
    }
}
