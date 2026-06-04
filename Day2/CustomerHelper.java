package Day2;

import java.util.InputMismatchException;
import java.util.Scanner;


public class CustomerHelper {

    public static String assesCustomer (int age, double salary) {
        
        final int MIN_AGE = 21;
        final double MANUAL_REVIEW_SALARY = 3_000_000;
        final double ELIGIBLE_SALARY = 8_000_000;
    
            if (age <= MIN_AGE) {
                return "Not Eligible";
            } else if (salary >= ELIGIBLE_SALARY){
                return "Eligible";
            } else if (salary >= MANUAL_REVIEW_SALARY){
                return "Manual review";
            } else {
                return "Not eligible";
            }
        }

    public static Object[] getCustomerInput (Scanner input) {
        System.out.println("Enter customer name: ");
        String name = input.nextLine();
        
        try {
            System.out.println("Masukkan umur anda: ");
            int age = input.nextInt();

            System.out.println("Enter customer salary: ");
            double salary = input.nextDouble();

            input.nextLine();

            return new Object[] {name, age, salary};

        } catch (InputMismatchException e) {
            System.out.println("Invalid input, age must be an integer");
            input.nextLine();

            return null;
        }

    }

    public static void displayResult(String nama, String decision) {
        System.out.println(nama + " is " + decision);
        }

    public static boolean askContinue (Scanner input) {
        System.out.println("mau lanjut? (y/t)");
        String lanjut = input.nextLine();

        if (lanjut.equalsIgnoreCase("y")) { // lanjut == "y"
            return true;
        }
        return false;

        // return lanjut.equalsIgnoreCase("y");
        
    }
}