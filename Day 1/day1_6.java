import java.util.Scanner;

public class day1_6 {

    public static void main(String[] args) {

        String vokal = "aiueo";
        Scanner scan = new Scanner(System.in);

        System.out.println("Masukkan huruf: ");
        String huruf = scan.nextLine();
        huruf = huruf.substring(1,2).toLowerCase();

        if (vokal.contains(huruf)) {
            System.out.println(huruf + " adalah vokal");
        } else {
            System.out.println(huruf + " adalah konsonan");
        }

        
        }

    }
    
