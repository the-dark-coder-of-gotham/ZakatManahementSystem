package ZakatManagementSystem;

public class PrintUtils {

    // Main menu first seen when opening app
    public static void displayMainMenu(){
        System.out.println("\n\n\n--------------------------------ZAKAT MANAGEMENT SYSTEM--------------------------------");
        System.out.println("------------------Welcome to masjid Abdurahman ZAKAT MANAGEMENT SYSTEM-----------------");
        System.out.println("What do you want to continue as? : ");
        System.out.println("1.Donor \n2.Employee \n3.Needy");
        System.out.print("Choose an option (1, 2, 3): ");
    }


    public static void displayDonorMenu(){
        System.out.println("\n\n\n--------------------------------DONOR PORTAL--------------------------------");
        System.out.println("Be welcome generous donor. May Allah bless you and reward you for your intention!");
        System.out.println("Do you wish to donate anonymously?");
        System.out.println("1.Anonymous Donation \n2.Connect to donor account \n3.Exit to main menu");
        System.out.print("Choose an option (1, 2, 3): ");
    }


    public static void displayDonorAccountMenu(){
        System.out.println("\n\n\n--------------------------------DONOR PORTAL--------------------------------");
        System.out.println("Have an account already?");
        System.out.println("1.Connect \n2.Register \n3.Return");
        System.out.print("Choose an option (1, 2, 3): ");
    }


    public static void displayDonorDashboard(){
        System.out.println("\n\n\n--------------------------------DONOR DASHBOARD--------------------------------");
        System.out.println("Welcome back! Here you can make a donation or view the impact of your charity.");
        System.out.println("What would you like to do today?");
        System.out.println("1.Check My Impact (People Helped) \n2.Make a Donation \n3.View Rewards (Hadith) \n4.Log Out");
        System.out.print("Choose an option (1, 2, 3, 4): ");
    }

    public static void displayEmployeeMenu(){
        System.out.println("\n\n\n--------------------------------EMPLOYEE PORTAL--------------------------------");
        System.out.println("1.Login \n2.Exit to main menu");
        System.out.print("Choose an option (1, 2): ");
    }


    public static void displayEmployeeDashboard(){
        System.out.println("\n\n\n--------------------------------EMPLOYEE DASHBOARD--------------------------------");
        System.out.println("Authorized Access. Please select a management task from the list below:");
        System.out.println("1. Check Masjid Balance");
        System.out.println("2. View Recent Donations");
        System.out.println("3. View List of Needy Applicants");
        System.out.println("4. Register New Needy Recipient");
        System.out.println("5. Verify Needy Status");
        System.out.println("6. Record a New Donation");
        System.out.println("7. Distribute Donations");
        System.out.println("8. View Distribution History");
        System.out.println("9. Set Needy Priority Tier");
        System.out.println("10. Disconnect / Log Out");
        System.out.print("Choose an option (1-10): ");
    }


}
