package week3;

public class GameCharacter {
    private final String name;

    public GameCharacter(String name) {
        this.name = name;
    }

    public void introduce() {
        System.out.println("Character: " + name);
    }
}
