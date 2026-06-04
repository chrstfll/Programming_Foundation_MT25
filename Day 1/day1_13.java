import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class day1_13 {
    public static void main(String[] args) {
        // try{
        //         // buka file
        //     File file = new File("data.txt");

        //     // baca file
        //     Scanner reader = new Scanner(file);

        //     // tampilkan
        //     while (reader.hasNextLine()){
        //         String line = reader.nextLine();
        //         System.out.println(line);

        //     }
        //     // tutup file
        //     reader.close();
            
        // } catch (FileNotFoundException e){
        //     System.out.println("File tidak ditemukan");
        //     }
        
        try{
            // write
            FileWriter writer = new FileWriter("data.txt");

            // tulis
            writer.write("Hallo...\n");
            writer.close();
        
        } catch (IOException e){
            System.out.println("Ada eror");
        }
            
    }
}
