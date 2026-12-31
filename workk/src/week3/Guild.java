package week3;

public class Guild {
    private final Player[] members;

    public Guild(Player[] members) {
        this.members = members.clone();
    }

    public void showMembers() {
        System.out.println("Guild members:");
        for (Player player : members) {
            System.out.println(player.getName());
        }
    }
}
