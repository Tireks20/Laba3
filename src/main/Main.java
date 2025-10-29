package main;

import droids.BattleDroid;
import droids.SupportDroid;
import droids.Droid;
import battle.Battle;
import utils.FileManager;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final ArrayList<Droid> droids = new ArrayList<>();
    private static String battleLog = "";
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            printMenu();
            int choice = getChoice();

            switch (choice) {
                case 1 -> createDroid();
                case 2 -> showDroids();
                case 3 -> startOneVsOne();
                case 4 -> startTeamBattle();
                case 5 -> saveBattle();
                case 6 -> replayBattle();
                case 7 -> {
                    System.out.println("Гру завершено!");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Невірна опція!");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\nМеню:");
        System.out.println("1. Створити дроїда");
        System.out.println("2. Показати дроїдів");
        System.out.println("3. Бій 1 на 1");
        System.out.println("4. Командний бій");
        System.out.println("5. Зберегти бій");
        System.out.println("6. Відтворити бій");
        System.out.println("7. Вийти");
        System.out.print("Виберіть: ");
    }

    private static int getChoice() {
        while (!scanner.hasNextInt()) {
            System.out.println("Будь ласка, введіть число!");
            scanner.next();
        }
        int choice = scanner.nextInt();
        scanner.nextLine(); // Очистка буфера
        return choice;
    }

    private static void createDroid() {
        System.out.print("Введіть ім'я дроїда: ");
        String name = scanner.nextLine();
        System.out.print("Тип дроїда (1 - Бойовий, 2 - Підтримка): ");
        int type = getChoice();

        Droid droid = switch (type) {
            case 1 -> new BattleDroid(name);
            case 2 -> new SupportDroid(name);
            default -> {
                System.out.println("Невірний тип!");
                yield null;
            }
        };

        if (droid != null) {
            droids.add(droid);
            System.out.println("Дроїд " + name + " створено!");
        }
    }

    private static void showDroids() {
        if (droids.isEmpty()) {
            System.out.println("Немає дроїдів!");
            return;
        }
        System.out.println("Список дроїдів:");
        for (int i = 0; i < droids.size(); i++) {
            Droid d = droids.get(i);
            System.out.println(i + ". " + d.getName() +
                    " (здоров'я: " + d.getHealth() + ", шкода: " + d.getDamage() + ")");
        }
    }

    private static void startOneVsOne() {
        if (droids.size() < 2) {
            System.out.println("Потрібно щонайменше 2 дроїди!");
            return;
        }
        int d1 = selectDroid("першого");
        int d2 = selectDroid("другого");
        if (d1 != -1 && d2 != -1 && d1 != d2) {
            battleLog = Battle.fightOneVsOne(droids.get(d1), droids.get(d2));
        } else if (d1 == d2) {
            System.out.println("Не можна вибрати одного й того ж дроїда!");
        }
    }

    private static void startTeamBattle() {
        if (droids.size() < 2) {
            System.out.println("Потрібно щонайменше 2 дроїди!");
            return;
        }

        ArrayList<Droid> team1 = selectTeam("Команди 1");
        ArrayList<Droid> team2 = selectTeam("Команди 2");

        if (team1.isEmpty() || team2.isEmpty()) {
            System.out.println("Команди не сформовано!");
            return;
        }

        battleLog = Battle.fightTeamVsTeam(team1, team2);
    }

    private static ArrayList<Droid> selectTeam(String teamName) {
        ArrayList<Droid> team = new ArrayList<>();
        System.out.println("Виберіть дроїдів для " + teamName + " (введіть номери, -1 для завершення):");
        while (true) {
            int index = getChoice();
            if (index == -1) break;
            if (index >= 0 && index < droids.size()) {
                team.add(droids.get(index));
            } else {
                System.out.println("Невірний номер!");
            }
        }
        return team;
    }

    private static int selectDroid(String order) {
        System.out.print("Виберіть " + order + " дроїда (0-" + (droids.size() - 1) + "): ");
        int index = getChoice();
        if (index >= 0 && index < droids.size()) {
            return index;
        } else {
            System.out.println("Невірний вибір!");
            return -1;
        }
    }

    private static void saveBattle() {
        if (battleLog.isEmpty()) {
            System.out.println("Немає бою для збереження!");
            return;
        }
        System.out.print("Введіть ім'я файлу: ");
        String filename = scanner.nextLine();
        FileManager.saveBattle(battleLog, filename);
    }

    private static void replayBattle() {
        System.out.print("Введіть ім'я файлу: ");
        String filename = scanner.nextLine();
        FileManager.replayBattle(filename);
    }
}