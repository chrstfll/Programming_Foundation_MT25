package Day2.Modularity_Java;

import java.util.Scanner;

import Day2.Modularity_Java.ReadFiles.InputHolder;

public class input {

    public static InputHolder inputNew (Scanner input) {
        InputHolder data = new InputHolder();

        System.out.print("Masukan nama anda : ");
        data.name = input.nextLine();

        System.out.print("Masukan usia anda : ");
        data.age = Integer.parseInt(input.nextLine());

        System.out.print("Masukan salary anda : ");
        data.salary = Double.parseDouble(input.nextLine());

        return data;
    }
    
}
