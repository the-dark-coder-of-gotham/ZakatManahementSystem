package ZakatManagementSystem;

//MKS
public class Masjid {
    String masjid_name;
    double masjid_balance;
    String masjid_account_number;

    Donation[] masjidDonation_list = new Donation[100];
    Distribution[] masjidDistribution_list = new Distribution[100];
    Needy[] masjid_needy_list = new Needy[1000];
    Proof[] masjid_proof_list = new Proof[1000];
    Donor[] masjid_donor_list = new Donor[1000];
    Employee[] masjid_employee_list = new Employee[1000];

    //counts to keep track of the ids as well as the number of element in arrays
    int donationCount = 0;
    int distributionCount = 0;
    int needyCount = 0;
    int proofCount = 0;
    int donorCount = 0;
    int employeeCount = 0;


// masjid constructor
    public Masjid(String masjid_name, double masjid_balance,String masjid_account_number){
        this.masjid_name= masjid_name;
        this.masjid_balance=masjid_balance;
        this.masjid_account_number=masjid_account_number;
    }

    //function to help you create the other functions. you can use these to create and add the different entities

    //this one is to add donations to the donation list in masjid it will create the object and add it directly just use it
    public void addDonation(int donor_id, double amount ){
        Donation new_donation= new Donation(this.donationCount+1, donor_id,amount);
        this.masjidDonation_list[this.donationCount]=new_donation;
        this.donationCount++;
        this.masjid_balance += amount;
    }

    //same thing but for distribution
    public void addDistribution(int needy_id, double amount) {
        if (this.masjid_balance >= amount) {
            Distribution new_dist = new Distribution(this.distributionCount + 1, needy_id, amount);

            this.masjidDistribution_list[this.distributionCount] = new_dist;
            this.distributionCount++;

            this.masjid_balance -= amount;

        } else {
            System.out.println("Error: Insufficient funds in Masjid balance!");
        }
    }


    public void addEmployee(String name, String family_name, String ikad, String userid, String password) {
        Employee newEmployee = new Employee(this.employeeCount + 1, name, family_name, ikad, userid, password);
        this.masjid_employee_list[this.employeeCount] = newEmployee;
        this.employeeCount++;
    }

    // Method to create and add a Proof document
    // We pass 0 and null for the unused masjid_id and writer fields to satisfy your current constructor
    public void addProof(int needy_id, String url) {
        Proof newProof = new Proof(this.proofCount + 1, needy_id, url);
        this.masjid_proof_list[this.proofCount] = newProof;
        this.proofCount++;
    }

    // Method to create and add a Needy person
    public void addNeedy(String name, String family, String birth_date, String address, String ikad, int tier, String account, String username, String password, String verification_status, double distribution_amount, String distribution_status) {
        Needy newNeedy = new Needy(this.needyCount + 1, name, family, birth_date, address, ikad, tier, account, username, password, verification_status, distribution_amount, distribution_status);
        this.masjid_needy_list[this.needyCount] = newNeedy;
        this.needyCount++;
    }


    // Method to create and add a Donor
    public void addDonor(String name, String number, int people_helped, String city, String email, String password, double total_donated) {
        Donor newDonor = new Donor(this.donorCount + 1, name, number, people_helped, city, email, password, total_donated);
        this.masjid_donor_list[this.donorCount] = newDonor;
        this.donorCount++;
    }

}