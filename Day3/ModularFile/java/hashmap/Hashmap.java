package ModularFile.java.hashmap;

import java.util.HashMap;

public class Hashmap{
    public static void main(String[] args) {
        HashMap<String, Integer> summary = new HashMap<>();

        summary.put("Eligible", 0);
        summary.put("Not Eligible", 0);
        summary.put("Manual Review", 0);

        // before
        System.out.println(summary);

        summary.put("Eligible", summary.get("Eligible") +1);
        // after
        System.out.println(summary);
    }
    
}
