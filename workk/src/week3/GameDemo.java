package week3;

public class GameDemo {
    public static void main(String[] args) {
        Warrior warrior = new Warrior("Knight");
        warrior.introduce();
        warrior.attack();

        Player player1 = new Player("Alex");
        Player player2 = new Player("Sam");
        player1.showInventory();

        Player[] players = {player1, player2};
        Guild guild = new Guild(players);
        guild.showMembers();
    }
}
