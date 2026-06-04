package Day2;

import java.util.Scanner;

public class day2_5 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        while (true) {
            
            // input
            Object[] customerData = CustomerHelper.getCustomerInput(scan);

            if (customerData != null) {
                String name = (String) customerData[0];
                int age = (int) customerData[1];
                double salary = (double) customerData[2];

                // process
                String decision = CustomerHelper.assesCustomer(age, salary);

                // output
                CustomerHelper.displayResult(name, decision);
            }

            if (!CustomerHelper.askContinue(scan)){
                System.out.println("Program selesai");
                break;
            }
        }
        scan.close();
        
    }
}

                