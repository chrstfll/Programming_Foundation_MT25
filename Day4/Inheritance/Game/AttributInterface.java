package Day4.Game;

interface AttributInterface {
    String NEGARA = "INDONESIA";
    void attack();
    void move();
    default void respawn(){
        System.out.println("Skill issue dek");
    };
}
