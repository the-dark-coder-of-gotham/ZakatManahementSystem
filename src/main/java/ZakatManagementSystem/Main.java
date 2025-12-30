package ZakatManagementSystem;
//MKS is used as an abreviation to Mouhamed Keba Seck / Matric No: 2515189


import java.io.FileWriter;
import java.util.Scanner;
import java.io.IOException;

//Main class: MKS
public class Main {
    // Initialize here scanner because it is going to be used all over.
    //Also initializing masjid at once as it is the same masjid not many.
    /*
    don't forget that this system is for one defined masjid not many.
     So here the masjid is the center of the system so it is an already existing fix object that you can manipulate later
     */
    static Masjid abdurahman = new Masjid("Masjid Abdurahman",0.00,"123-456-7890");


    //main method: MKS
    public static void main(String[] args) {
        //Using a while loop so that app does not stop
        boolean running = true;
        while(running){

            //displaying the main menu
            PrintUtils.displayMainMenu();

            //the function is for making sure the choices are valid
            //Different scenarios for different users
            //Must add error handling here for non number cases.
            switch (Utils.validChoice(3)) {
                case 1:
                    donor();
                    break;
                case 2:
                    employee();
                    break;
                case 3:
                    needy();
                    break;
            }

            //temporary exit to not have infinite loop will use later to stop when exited iif we actually want to add exit ???????
            //running = false;
        }
    }


    //Donor Scenario: MKS
    static void donor(){

        //use a while loop to stay in donor portal until exited
        boolean donorLoop = true;
        while (donorLoop) {

            PrintUtils.displayDonorMenu();
            switch (Utils.validChoice(3)) {
                case 1:
                    // method for anonymous donations
                    //you guys need to implement this: anonymousOnlineDonation();
                    //just a clue use the methods I have made in masjid they will make your job easier
                    break;
                case 2:
                    handleDonorAccount();
                    break;
                case 3:
                    donorLoop = false;
                    break;
            }
        }

    }

    //MKS
    //loop for choosing connection or registration
    static void handleDonorAccount(){
        boolean donor_account_loop=true;
        while(donor_account_loop){
            PrintUtils.displayDonorAccountMenu();
            switch (Utils.validChoice(3)) {
                case 1:
                    handleDonorConnection();
                    break;
                case 2:
                    //in case the user does nor already have an account
                    //another clue use the methods in have made in masjid fore here also
                    //Also just
                    //you guys need to implement this: donorRegistration()
                    break;
                case 3:
                    donor_account_loop=false;
                    break;
            }
        }

    }



    //MKS
    static void handleDonorConnection(){
        //you guys need to implement this: boolean donor_connected= donorConnect()
        //this method will be a method of the masjid class you will need to iterate trough the donor list and check the usernames and password
            /*
             It will output a boolean value that will start the loop if succesfully connected
             or just tell him he inputed wrong credentials.
             No need to loop inside as this external loop will handle it
            */
        //temporary connected validator, to remove after the connect() function has been implemented.
        boolean donor_connected= true;
        while (donor_connected){
            PrintUtils.displayDonorDashboard();
            switch (Utils.validChoice(4)) {
                case 1:
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    donor_connected=false;
                    break;
            }
        }
    }





    //MKS
    static void employee(){
        // first loop for coming back to connection menu after log out
        boolean employee_loop=true;
        while(employee_loop){
            PrintUtils.displayEmployeeMenu();
            switch (Utils.validChoice(2)) {
                case 1:
                    handleEmployeeConnection();
                    break;
                case 2:
                    employee_loop=false;
                    break;
            }
        }
    }




    //MKS
    static void handleEmployeeConnection(){
        //you guys need to implement this: boolean connected= connect()
            /*
             It will output a boolean value that will start the loop if succesfully connected
             or just tell him he inputed wrong credentials.
             No need to loop inside as this external loop will handle it
            */

        //temporary connected validator, to remove after the connect() function has been implemented.
        boolean emp_connected= true;
        while(emp_connected){
            PrintUtils.displayEmployeeDashboard();
            //Everything under here will be functions to implement.
            switch (Utils.validChoice(10)) {
                case 1:
                    // Check_balance()
                    break;
                case 2:
                    // Check_recent_donations
                    break;
                case 3:
                    // check_list_of_needy
                    break;
                case 4:
                    // Add_recipient_to_needy
                    break;
                case 5:
                    // verify_needy
                    break;
                case 6:
                    // Add_donation
                    break;
                case 7:
                    // Distribution_donations
                    break;
                case 8:
                    // Check_distribution_list
                    break;
                case 9:
                    // Set_needy_tier
                    break;
                case 10:
                    // disconnect
                    emp_connected = false;
                    break;
            }
        }
    }





    static void needy(){

    }


    //function for validating choices done by user



    static void loadData(){

    }


    static void saveData(){

    }

}




