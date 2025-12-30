package ZakatManagementSystem;

class Distribution {
    int distribution_id;
    int needy_id;
    double donation_Amount;

    public Distribution(int distribution_id, int needy_id, double donation_Amount) {
        this.distribution_id = distribution_id;
        this.needy_id = needy_id;
        this.donation_Amount = donation_Amount;
    }
}
