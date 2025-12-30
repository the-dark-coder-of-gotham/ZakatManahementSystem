package ZakatManagementSystem;

import java.util.Scanner;

//MKS
//need to add error handling in here
public class Utils {
    static Scanner reader= new Scanner(System.in);
    public static int validChoice(int limit){
        int val_choice= reader.nextInt();
        String valid_list="1";
        for (int i=2;i<=limit;i++){
            valid_list += ", "+i;
        }
        while(val_choice < 1 || val_choice > limit){
            System.out.println("Invalid choice!");
            System.out.print("Choose a valid option ("+ valid_list + "): ");
            val_choice= reader.nextInt();
        }
        return val_choice;
    }
}
