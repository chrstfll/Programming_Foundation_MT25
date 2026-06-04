import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class bacaData {
    public static List<model.Customer> fileReader(String filePath) throws IOException {
        List<model.Customer> data = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            reader.readLine();

            String row;
            while ((row = reader.readLine()) != null) {
                String[] columns = row.split(",");
                model.Customer customer = new model.Customer(
                    columns[0], Integer.parseInt(columns[1]), Double.parseDouble(columns[2])
                );
                data.add(customer);
            }
        }

        return data;
    }
}