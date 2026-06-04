package Day3.Interface;

public class Mobil {
    String merk;
    String warna;
    public Mobil(String merk, String warna){
        this.merk = merk;
        this.warna = warna;
    }
    void Informasi(){
        System.out.println("Nama Mobil");
    }

    void Jalan(){
        System.out.println("Pelan");
    }
}
