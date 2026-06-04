package Day2.Modularity_Java.ReadFiles;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class BacaData {
    public static List<InputHolder> bacaFile(String filePath) throws IOException {
        List<InputHolder> data = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            reader.readLine();

            String row;
            while ((row = reader.readLine()) != null) {
                String[] columns = row.split(",");
                InputHolder customer = new InputHolder();
                customer.name = columns[0];
                customer.age = Integer.parseInt(columns[1]);
                customer.salary = Double.parseDouble(columns[2]);

                data.add(customer);
            }
        }

        return data;
    }
}

