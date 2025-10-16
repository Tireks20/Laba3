package main;

import droids.BattleDroid;
import droids.SupportDroid;
import droids.Droid;
import battle.Battle;
import utils.FileManager;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Droid> droids = new ArrayList<>();
        String battleLog = "";
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nМеню:");
            System.out.println("1. Створити дроїда");
            System.out.println("2. Показати дроїдів");
            System.out.println("3. Бій 1 на 1");
            System.out.println("4. Командний бій");
            System.out.println("5. Зберегти бій");
            System.out.println("6. Відтворити бій");
            System.out.println("7. Вийти");

            System.out.print("Виберіть: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.print("Введіть ім'я дроїда: ");
                String name = scanner.nextLine();
                System.out.print("Тип дроїда (1 - Бойовий, 2 - Підтримка): ");
                int type = scanner.nextInt();
                if (type == 1) {
                    droids.add(new BattleDroid(name));
                } else if (type == 2) {
                    droids.add(new SupportDroid(name));
                } else {
                    System.out.println("Невірний тип!");
                    continue;
                }
                System.out.println("Дроїд " + name + " створено!");
            } else if (choice == 2) {
                System.out.println("Список дроїдів:");
                for (int i = 0; i < droids.size(); i++) {
                    Droid d = droids.get(i);
                    System.out.println(i + ". " + d.getName() + " (здоров'я: " + d.getHealth() + ", шкода: " + d.getDamage() + ")");
                }
            } else if (choice == 3) {
                if (droids.size() < 2) {
                    System.out.println("Потрібно щонайменше 2 дроїди!");
                    continue;
                }
                System.out.print("Виберіть першого дроїда (0-" + (droids.size() - 1) + "): ");
                int droid1 = scanner.nextInt();
                System.out.print("Виберіть другого дроїда (0-" + (droids.size() - 1) + "): ");
                int droid2 = scanner.nextInt();
                if (droid1 >= 0 && droid1 < droids.size() && droid2 >= 0 && droid2 < droids.size()) {
                    battleLog = Battle.fightOneVsOne(droids.get(droid1), droids.get(droid2));
                } else {
                    System.out.println("Невірний вибір!");
                }
            } else if (choice == 4) {
                if (droids.size() < 2) {
                    System.out.println("Потрібно щонайменше 2 дроїди!");
                    continue;
                }
                ArrayList<Droid> team1 = new ArrayList<>();
                ArrayList<Droid> team2 = new ArrayList<>();
                System.out.println("Виберіть дроїдів для Команди 1 (введіть номери, -1 для завершення):");
                while (true) {
                    int index = scanner.nextInt();
                    if (index == -1) break;
                    if (index >= 0 && index < droids.size()) {
                        team1.add(droids.get(index));
                    } else {
                        System.out.println("Невірний номер!");
                    }
                }
                System.out.println("Виберіть дроїдів для Команди 2 (введіть номери, -1 для завершення):");
                while (true) {
                    int index = scanner.nextInt();
                    if (index == -1) break;
                    if (index >= 0 && index < droids.size()) {
                        team2.add(droids.get(index));
                    } else {
                        System.out.println("Невірний номер!");
                    }
                }
                if (team1.isEmpty() || team2.isEmpty()) {
                    System.out.println("Команди не сформовано!");
                } else {
                    battleLog = Battle.fightTeamVsTeam(team1, team2);
                }
            } else if (choice == 5) {
                if (battleLog.isEmpty()) {
                    System.out.println("Немає бою для збереження!");
                } else {
                    System.out.print("Введіть ім'я файлу: ");
                    String filename = scanner.nextLine();
                    FileManager.saveBattle(battleLog, filename);
                }
            } else if (choice == 6) {
                System.out.print("Введіть ім'я файлу: ");
                String filename = scanner.nextLine();
                FileManager.replayBattle(filename);
            } else if (choice == 7) {
                System.out.println("Гру завершено!");
                break;
            } else {
                System.out.println("Невірна опція!");
            }
        }
        scanner.close();
    }
}