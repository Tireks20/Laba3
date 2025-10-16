package battle;

import droids.Droid;
import java.util.ArrayList;

public class Battle {
    public static String fightOneVsOne(Droid droid1, Droid droid2) {
        StringBuilder log = new StringBuilder();
        log.append("Бій 1 на 1: " + droid1.getName() + " проти " + droid2.getName() + "\n");

        while (droid1.isAlive() && droid2.isAlive()) {
            droid2.takeDamage(droid1.getDamage());
            log.append(droid1.getName() + " атакує " + droid2.getName() + ", здоров'я: " + droid2.getHealth() + "\n");
            System.out.println(droid1.getName() + " атакує " + droid2.getName() + ", здоров'я: " + droid2.getHealth());

            if (droid2.isAlive()) {
                droid1.takeDamage(droid2.getDamage());
                log.append(droid2.getName() + " атакує " + droid1.getName() + ", здоров'я: " + droid1.getHealth() + "\n");
                System.out.println(droid2.getName() + " атакує " + droid1.getName() + ", здоров'я: " + droid1.getHealth());
            }
        }

        if (droid1.isAlive()) {
            log.append(droid1.getName() + " переміг!\n");
            System.out.println(droid1.getName() + " переміг!");
        } else {
            log.append(droid2.getName() + " переміг!\n");
            System.out.println(droid2.getName() + " переміг!");
        }
        return log.toString();
    }

    public static String fightTeamVsTeam(ArrayList<Droid> team1, ArrayList<Droid> team2) {
        StringBuilder log = new StringBuilder();
        log.append("Командний бій: Команда 1 проти Команди 2\n");

        while (!team1.isEmpty() && !team2.isEmpty()) {
            Droid droid1 = team1.get(0);
            Droid droid2 = team2.get(0);

            droid2.takeDamage(droid1.getDamage());
            log.append(droid1.getName() + " атакує " + droid2.getName() + ", здоров'я: " + droid2.getHealth() + "\n");
            System.out.println(droid1.getName() + " атакує " + droid2.getName() + ", здоров'я: " + droid2.getHealth());

            if (!droid2.isAlive()) {
                team2.remove(0);
            }

            if (!team2.isEmpty()) {
                droid1 = team1.get(0);
                droid2 = team2.get(0);
                droid1.takeDamage(droid2.getDamage());
                log.append(droid2.getName() + " атакує " + droid1.getName() + ", здоров'я: " + droid1.getHealth() + "\n");
                System.out.println(droid2.getName() + " атакує " + droid1.getName() + ", здоров'я: " + droid1.getHealth());

                if (!droid1.isAlive()) {
                    team1.remove(0);
                }
            }
        }

        if (team1.isEmpty()) {
            log.append("Команда 2 перемогла!\n");
            System.out.println("Команда 2 перемогла!");
        } else {
            log.append("Команда 1 перемогла!\n");
            System.out.println("Команда 1 перемогла!");
        }
        return log.toString();
    }
}