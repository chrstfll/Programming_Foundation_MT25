package Day2;

import java.util.InputMismatchException;
import java.util.Scanner;


public class day2_4 {
    public static void logic(String nama, int umur, Double penghasilan) {
        
        final int MIN_AGE = 21;
        final float MIN_SALARY = 3_000_000;
        final float SALARY = 8_000_000;
            String decision;
            if (umur >= MIN_AGE && penghasilan >= SALARY) {
                decision = "Auto Approve";
            } else if (umur >= MIN_AGE && penghasilan >= MIN_SALARY) {
                decision = "Manual review";
            } else {
                decision = "Not Eligible";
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

        return lanjut.equalsIgnoreCase("y");
        
    }
}