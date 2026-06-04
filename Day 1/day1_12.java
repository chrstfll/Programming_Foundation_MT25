import java.util.Scanner;

public class day1_12 {
    public static void main(String[] args) {
        
        while(true){
            Scanner scan = new Scanner(System.in);
            System.out.println("Lanjut atau tidak? (Y/N)");
            String answer = scan.nextLine();
            String decision;
            
            if(answer.equalsIgnoreCase("Y")){
                System.out.println("Masukkan nama anda: ");
                String nama = scan.nextLine();

                System.out.println("Masukkan umur anda: ");
                int umur = scan.nextInt();

                System.out.println("Masukkan penghasilan anda: ");
                float penghasilan = scan.nextFloat();
                
                int MIN_AGE = 21;
                float MIN_SALARY = 3000000;
                float SALARY = 8000000;

                System.out.println("=====REKAP=====");
                System.out.println(nama);
                System.out.println(umur);
                System.out.println(penghasilan);

                // LOGIKA
                if(umur >= MIN_AGE && penghasilan >= SALARY){
                    decision = "Auto Approve";
                    // System.out.println("Auto Approval");
                } else if (umur >= MIN_AGE && penghasilan >= MIN_SALARY){
                    decision = "Manual review";
                    // System.out.println("Manual review");
                }
                else {
                    decision = "Not Eligible";
                    // System.out.println("Not Eligible");
                }
                
                // Dont Repeat Your Self
                System.out.println(nama + " is " + decision);
                }

            else if(answer.equalsIgnoreCase("N")){
                break;
            }

            else{
                System.out.println("Input tidak sesuai");
                break;
            }
        }
    }
}
