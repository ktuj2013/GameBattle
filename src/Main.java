import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Battle battle1 = new Battle();
        Hero testPlayer = new Warrior("Warrior", 100.0, 16, 40.0, 16.0, true);
        Hero testPlayer2 = new Mage("Mage", 70.0, 12, 25.0, 14.0, true);
        testPlayer.setPosition(new Position(39, 0));
        testPlayer2.setPosition(new Position(0, 0));
        String[][] map = battle1.dungeon(40, 15, testPlayer, testPlayer2);
        printMap(map, testPlayer);
        map = battle1.dungeon(40, 15, testPlayer2, testPlayer);
        printMap(map, testPlayer2);
        /*testPlayer.setPosition(new Position(0, 14));
        map = battle1.dungeon(40, 15, testPlayer);
        printMap(map);*/

        for (int i = 0; i < Players.values().length; i++) {
            System.out.println((i + 1) + ")" + Players.values()[i]);
        }
        System.out.println("Welcome to the game of battle, Player 1!");
        Hero firstHero = chooseHero();
        System.out.println("Ты выбрал " + firstHero.getName() + " своим героем!");
        String pvpOrPve;
        while (true) {
            try {
                String f = input("PVP or PVE?");
                if ((f != null && f.equals("PVP")) || (f != null && f.equals("PVE"))) {
                    pvpOrPve = f;
                    break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Try again!");
            }
        }

        Hero secondHero = null;
        if (pvpOrPve.equals("PVE")) {
            String adv;
            while (true) {
                try {
                    String f = input("Если хочешь на тренировку, нажми 1, если в подземелье, то 2?");
                    if ((f != null && f.equals("1")) || (f != null && f.equals("2"))) {
                        adv = f;
                        break;
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! Try again!");
                }
            }
            if (adv.equals("2")) {

            }
            secondHero = randomHero();
            System.out.println("Твоим противником становится " + secondHero.getName() + "!");
            secondHero.setIsGamerPlay(false);
        } else {
            for (int i = 0; i < Players.values().length; i++) {
                System.out.println((i + 1) + ")" + Players.values()[i]);
            }
            System.out.println("Welcome to the game of battle, Player 2!");
            secondHero = chooseHero();
        }

        //Hero[] heroes = battle1.coin(firstHero, secondHero);

        battle1.battle(firstHero, secondHero);
    }

    public static Hero createPlayer(Players player) {
        if (player == Players.Mage) {
            return new Mage("Mage", 70.0, 12, 25.0, 14.0, true);
        }
        if (player == Players.Priest) {
            return new Priest("Priest", 90.0, 12, 35.0, 12.0, true);
        }
        if (player == Players.Rogue) {
            return new Rogue("Rogue", 80.0, 14, 30.0, 15.0, true);
        }
        if (player == Players.Warrior) {
            return new Warrior("Warrior", 100.0, 16, 40.0, 16.0, true);
        }
        return null;
    }

    public static Hero chooseHero() {
            try {
                int number = Integer.parseInt(input("Выбери героя цифрой!"));
                if (number < 1 || number > Players.values().length) {
                    System.out.println("Invalid input! Try again!");
                    return chooseHero();
                }
                return createPlayer(Players.values()[number - 1]);
            } catch (NumberFormatException e) {
                System.out.println("Это не цифра!");
                return chooseHero();
            }
    }

    public static Hero randomHero() {
        Random random = new Random();
        int index = random.nextInt(Players.values().length);
        return createPlayer(Players.values()[index]);
    }

    public static String input(String label) {
        System.out.println(label);
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        return input;
    }

    public static void printMap(String[][] map, Hero hero) {
        int startRow = 0;
        int startCol = 0;
        int endRow = map.length - 1;
        int endCol = map[endRow].length - 1;
        if (map[0][0].equals("*") || map[0][0].equals(hero.getName())) {
            System.out.print("╔");
        }

        for (int col = 0; col < map[0].length; col++) {
            if (map[0][col].equals("*") || map[0][col].equals(hero.getIcon())) {
                System.out.print("═");
            } else {
                System.out.print(" ");
            }
        }


        if (map[0][endCol].equals("*") || map[0][endCol].equals(hero.getIcon())) {
            System.out.print("╗");
        }


        System.out.println();
        for (int i = 0; i < map.length; i++) {
            boolean isHero = false;
            for (int j = 0; j < map[i].length; j++) {
                if (map[i][j].equals(hero.getIcon()) || map[i][j].equals("*")) {
                    isHero = true;
                }
            }

            if (isHero) {
                //if (map[i][0].equals("*") || map[i][0].equals(hero.getIcon())) {
                if (!map[i][0].equals(" ") || map[i][0].equals(hero.getIcon())) {
                    System.out.print("║");
                }
                for (int j = 0; j < map[i].length; j++) {
                    System.out.print(map[i][j]);
                }
                if (map[i][map[i].length - 1].equals("*") || map[i][map[i].length - 1].equals(hero.getIcon())) {
                    System.out.print("║");
                }
                System.out.println();
            }
        }

        if (map[endRow][0].equals("*") || map[endRow][0].equals(hero.getIcon())) {
            System.out.print("╚");
        }

        for (int col = 0; col < map[endRow].length; col++) {
            if (map[endRow][col].equals("*") || map[endRow][col].equals(hero.getIcon())) {
                System.out.print("═");
            } else {
                System.out.print(" ");
            }
        }


        if (map[endRow][endCol].equals("*") || map[endRow][endCol].equals(hero.getIcon())) {
            System.out.println("╝");
        }
        System.out.println();
    }
    public static void movement(int width, int height, Hero hero) {

    }
}

