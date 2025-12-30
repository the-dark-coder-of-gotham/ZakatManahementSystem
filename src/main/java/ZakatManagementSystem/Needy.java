package ZakatManagementSystem;

class Needy {
    int needy_id;
    String needy_name;
    String needy_family;
    String needy_birth_date;
    String needy_address;
    String needy_ikad;
    int needy_tier;
    String needy_account;
    String needy_username;
    String needy_password;
    String needy_verification_status;
    double needy_distribution_amount;
    String needy_distribution_status;

    public Needy(int needy_id, String needy_name, String needy_family, String needy_birth_date, String needy_address, String needy_ikad, int needy_tier, String needy_account, String needy_username, String needy_password, String needy_verification_status, double needy_distribution_amount, String needy_distribution_status) {
        this.needy_id = needy_id;
        this.needy_name = needy_name;
        this.needy_family = needy_family;
        this.needy_birth_date = needy_birth_date;
        this.needy_address = needy_address;
        this.needy_ikad = needy_ikad;
        this.needy_tier = needy_tier;
        this.needy_account = needy_account;
        this.needy_username = needy_username;
        this.needy_password = needy_password;
        this.needy_verification_status = needy_verification_status;
        this.needy_distribution_amount = needy_distribution_amount;
        this.needy_distribution_status = needy_distribution_status;
    }
}