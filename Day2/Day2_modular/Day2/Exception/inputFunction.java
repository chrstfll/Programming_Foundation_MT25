package Day2.Exception;
import java.util.Scanner;

public class inputFunction {

    public static void eligibleCheck (String name, int age, double salary){
        
        // Constanta
        final int MIN_AGE = 22;
        final double MANUAL_REVIEW_SALARY = 3_000_000;
        final double ELIGIBLE_SALARY = 8_000_000;
        String decision;

        if(age <= MIN_AGE) {
            decision = "Not Eligible!";
        } else if (salary >= ELIGIBLE_SALARY) {
            decision = "Eligible Salary!";
        } else if (salary >= MANUAL_REVIEW_SALARY) {
            decision = "Manual Review!";
        } else {
            decision = "Not Eligible!";
        }

        System.out.println(name + " " + decision);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String name;
        Integer age;
        Double salary;
        String choice; 

        try {
            while (true) {
            System.out.print("Masukan nama anda : ");
            name = input.nextLine();
            if (!name.matches("[a-zA-Z ]+")){
                throw new IllegalArgumentException("Nama harus huruf");
            }

            System.out.print("Masukan usia anda : ");
            age = Integer.parseInt(input.nextLine());

            System.out.print("Masukan penghasilan anda : ");
            salary = Double.parseDouble(input.nextLine());

            eligibleCheck(name, age, salary);
            
            System.out.print("Ingin lanjut? (Y/N) : ");
            choice = input.nextLine().trim().toLowerCase();
            
            if (choice.equals("y") || choice.equals("yes") || choice.equals("ya")){
                continue;
            }

            if (choice.equals("n") || choice.equals("no") || choice.equals("tidak")){
                break;
            }

            System.out.println("Pilihan tidak valid, program dihentikan.");
            break;
            }
        } 
        catch (Exception e ) {
            e.printStackTrace();
        }

        finally{
            input.close();
        }
    }
}
