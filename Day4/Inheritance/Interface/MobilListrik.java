package Day3.Interface;

import javax.sound.sampled.SourceDataLine;

public class MobilListrik extends Mobil {
    String bateraiHealth;
    String merk;
    public MobilListrik(String bateraiHealth){
        super(bateraiHealth, bateraiHealth);
        this.bateraiHealth = bateraiHealth;
    }

    @Override
    public void Jalan(){
        System.out.println("ngebut");
    }

    void panggilOrtu(){
        super.Informasi();
        super.Jalan();
    }
    public static void main(String[] args) {
        Mobil mobilListrik = new Mobil("Toyota", "Red");
        
    }
}
