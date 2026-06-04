import java.util.InputMismatchException;
import java.util.Scanner;

public class day2_2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        while (true) {
            try {
                String decision;
                    System.out.println("Masukkan nama anda: ");
                    String nama = scan.nextLine();
                    if (!nama.matches("[a-zA-Z ]+")) {
                        throw new IllegalArgumentException ("Nama tidak boleh mengandung angka atau simbol.");
                        
                    }

                    System.out.println("Masukkan umur anda: ");
                    int umur = Integer.parseInt(scan.nextLine());

                    System.out.println("Masukkan penghasilan anda: ");
                    Double penghasilan = Double.parseDouble(scan.nextLine());
            
                    int MIN_AGE = 21;
                    float MIN_SALARY = 3_000_000;
                    float SALARY = 8_000_000;

                    System.out.println("=====REKAP=====");
                    System.out.println("Nama: " + nama);
                    System.out.println("Umur: " + umur);
                    System.out.println("Penghasilan: " + penghasilan);

                    if (umur >= MIN_AGE && penghasilan >= SALARY) {
                        decision = "Auto Approve";
                    } else if (umur >= MIN_AGE && penghasilan >= MIN_SALARY) {
                        decision = "Manual review";
                    } else {
                        decision = "Not Eligible";
                    }

                    System.out.println(nama + " is " + decision);
                
                    
                System.out.println("Lanjut atau tidak? (Y/N)");
                String answer = scan.nextLine();
                if (answer.equalsIgnoreCase("Y")) { 
                    continue;
                } else if (answer.equalsIgnoreCase("N")) {
                    break;
                } else {
                    System.out.println("Input tidak sesuai");
                    break;
                }

            } catch (NumberFormatException e){
                System.out.println("Invalid input, harus berupa angka");
                continue;
            
            } catch (IllegalArgumentException e) {
                System.out.println("Eror " + e.getMessage());
                continue;
                
            }
            
        }
    }
}
