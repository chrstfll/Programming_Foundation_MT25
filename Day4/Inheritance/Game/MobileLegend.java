package Day4.Game;

public class MobileLegend {
    public static void main(String[] args) {
        AttributInterface saber = new Player("Saber");
        saber.respawn();
        // saber.NEGARA = "Amerika";
        System.out.println(saber.NEGARA);
        Character miya = new Player("Miya");
        System.out.println(miya.health);
    }
}
