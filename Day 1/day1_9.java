public class day1_9 {
    public static void main(String[] args) {
        int count = 0;
        while (count <= 5) {
            if(count == 3) {
                count++;
            continue; 
        } 
            System.out.println(count++);
        }
    }
}
