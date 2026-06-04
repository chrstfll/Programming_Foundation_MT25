package Day4.Game;

public abstract class Character implements AttributInterface {
    Integer health = 1000;
    Integer gold = 200;
    String namaChara;

    public Character(String namaChara){
        this.namaChara = namaChara;
    }
}
