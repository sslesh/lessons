package week3;

public class Warrior extends GameCharacter {
    public Warrior(String name) {
        super(name);
    }

    public void attack() {
        System.out.println("Warrior attacks!");
    }
}