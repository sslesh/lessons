public class Dota {
    String name;
    int hp;
    String atribute;
    public Dota(){
    }
    public Dota(String name, int hp, String atribute){
        this.name = name;
        this.hp = hp;
        this.atribute = atribute;

    }
    public Dota(String name, int hp){
        this.name = name;
        this.hp = hp;
        this.atribute = "none";
    }
}
