package Day2.Modularity_Java;

import java.util.Scanner;

public class asker {
    public static boolean askAgain (Scanner input) {
        System.out.print("Apakah mau lanjut? (Y/N) : ");
        String choice = input.nextLine().trim().toLowerCase();

        if (choice.equals("y") || choice.equals("yes") || choice.equals("ya")){
            return true;
        }

        return false;
    }
}
