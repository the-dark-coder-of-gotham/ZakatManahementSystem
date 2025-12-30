package ZakatManagementSystem;

class Donor {
    int donor_id;
    String donor_name;
    String donor_number;
    int donor_people_helped;
    String donor_city;
    String donor_email;
    String donor_password;
    double donor_total_donated;

    public Donor(int donor_id, String donor_name, String donor_number, int donor_people_helped, String donor_city, String donor_email, String donor_password, double donor_total_donated) {
        this.donor_id = donor_id;
        this.donor_name = donor_name;
        this.donor_number = donor_number;
        this.donor_people_helped = donor_people_helped;
        this.donor_city = donor_city;
        this.donor_email = donor_email;
        this.donor_password = donor_password;
        this.donor_total_donated = donor_total_donated;
    }


}
