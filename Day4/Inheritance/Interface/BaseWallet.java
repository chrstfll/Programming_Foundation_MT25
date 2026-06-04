package Day3.Interface;

public abstract class BaseWallet implements EWallet {
    String merk;
    Integer saldo;

    public BaseWallet(String merk, Integer saldo){
        this.merk = merk;
        this.saldo = saldo;
    }

    public void korupsiDana(){
        System.out.println("Mantap Enak");
    }

    @Override
    public void topUp(Integer dana){
        saldo += dana;
        System.out.println(saldo);
    }

    @Override
    public void saldo(){
        
    }
    public abstract void walletChina();
}
