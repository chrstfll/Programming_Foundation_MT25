package Day3.Interface;

public class Fifgroup {
    public static void main(String[] args) {
        EWallet gopay = new Gopay("Gopay", 0);
        gopay.topUp(10);
        // System.out.println(gopay.merk);
        BaseWallet dana = (BaseWallet) gopay;
        System.out.println(dana.merk);
    }
}
