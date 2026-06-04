public class Main2 {
    public static void main(String[] args) {

        // Object / instance
        Cust customer1 = new Cust("Rina", 24, 4_000_000, 1_000_000);
        customer1.Show_sumary();

        RiskAssessor assessor = new RiskAssessor();   
        String hasil = assessor.assess(customer1);
        System.out.println("Result: " + hasil);
    
    }
}
