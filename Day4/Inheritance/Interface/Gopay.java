package Day3.Interface;

public class Gopay extends BaseWallet {
    public Gopay(String merk, Integer saldo){
        super(merk, saldo);
    }

    @Override
    public void walletChina(){
        System.out.println("ChingChongHua");
    }

    @Override
    public void pay(){
    }

    @Override
    public void refund(){
    }

    @Override
    public void withdraw(){
    }

    @Override
    public void saldo(){
    }
    
}
