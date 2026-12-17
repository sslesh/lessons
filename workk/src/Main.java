import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Dota dotaViper = new Dota();
        dotaViper.hp = 550;
        dotaViper.name = "Viper";
        dotaViper.atribute = "Agility";

        System.out.println(dotaViper.hp + " " + dotaViper.atribute + " "+ dotaViper.name);

        Dota dotaBara = new Dota("Bara", 600, "Strength");
        System.out.println(dotaBara.name);
        System.out.println(dotaBara.hp);
        System.out.println(dotaBara.atribute);


        Dota dotaPugna = new Dota("Pugna", 500);
        System.out.println(dotaPugna.name);
        System.out.println(dotaPugna.hp);
        System.out.println(dotaPugna.atribute);
    }
}