import java.util.Scanner;

public class day1_7 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Masukkan nama anda: ");
        String nama = scan.nextLine();

        System.out.println("Masukkan umur anda: ");
        int umur = scan.nextInt();

        System.out.println("Masukkan penghasilan anda: ");
        float penghasilan = scan.nextFloat();
        
        int MIN_AGE = 21;
        float MIN_SALARY = 3000000;

        System.out.println("=====REKAP=====");
        System.out.println(nama);
        System.out.println(umur);
        System.out.println(penghasilan);

        // LOGIKA
        if(umur >= MIN_AGE && penghasilan >= MIN_SALARY){
            System.out.println("Eligible");
        } else {
            System.out.println("Not Eligible");
        }
    }
}
