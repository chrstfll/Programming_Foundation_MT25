package Day2.Modularity_Java;

import java.util.Scanner;

import Day2.Modularity_Java.ReadFiles.EligibleCheck;
import Day2.Modularity_Java.ReadFiles.InputHolder;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            while (true) {
                InputHolder data = input.inputNew(scanner);
                String decision = EligibleCheck.checkEligible(data.name, data.age, data.salary);
                display.display_print(data.name, decision);

                if (!asker.askAgain(scanner)) {
                    break;
                }
            }
        } catch (Exception error) {
            System.out.println("Input tidak valid: " + error.getMessage());
        } finally {
            scanner.close();
        }
    }
}
