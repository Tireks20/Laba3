package battle;

import droids.Droid;
import java.util.ArrayList;

public class Battle {

    public static String fightOneVsOne(Droid droid1, Droid droid2) {
        StringBuilder log = new StringBuilder();
        log.append("Бій 1 на 1: ").append(droid1.getName()).append(" проти ").append(droid2.getName()).append("\n");

        Droid attacker = droid1, defender = droid2;
        boolean firstTurn = true;

        while (droid1.isAlive() && droid2.isAlive()) {
            defender.takeDamage(attacker.getDamage());
            log.append(attacker.getName()).append(" атакує ").append(defender.getName())
                    .append(", здоров'я: ").append(defender.getHealth()).append("\n");
            System.out.println(attacker.getName() + " атакує " + defender.getName() + ", здоров'я: " + defender.getHealth());

            if (!defender.isAlive()) break;

            // Міняються ролі
            Droid temp = attacker;
            attacker = defender;
            defender = temp;
        }

        Droid winner = droid1.isAlive() ? droid1 : droid2;
        log.append(winner.getName()).append(" переміг!\n");
        System.out.println(winner.getName() + " переміг!");
        return log.toString();
    }

    public static String fightTeamVsTeam(ArrayList<Droid> team1, ArrayList<Droid> team2) {
        StringBuilder log = new StringBuilder();
        log.append("Командний бій: Команда 1 проти Команди 2\n");

        ArrayList<Droid> activeTeam1 = new ArrayList<>(team1);
        ArrayList<Droid> activeTeam2 = new ArrayList<>(team2);

        while (!activeTeam1.isEmpty() && !activeTeam2.isEmpty()) {
            Droid d1 = activeTeam1.get(0);
            Droid d2 = activeTeam2.get(0);

            // Атака: команда 1 → команда 2
            performAttack(d1, d2, activeTeam2, log);
            if (activeTeam2.isEmpty()) break;

            // Атака: команда 2 → команда 1
            performAttack(d2, d1, activeTeam1, log);
        }

        String winner = activeTeam1.isEmpty() ? "Команда 2" : "Команда 1";
        log.append(winner).append(" перемогла!\n");
        System.out.println(winner + " перемогла!");
        return log.toString();
    }

    // Приватний метод для атаки
    private static void performAttack(Droid attacker, Droid defender, ArrayList<Droid> defenderTeam, StringBuilder log) {
        defender.takeDamage(attacker.getDamage());
        log.append(attacker.getName()).append(" атакує ").append(defender.getName())
                .append(", здоров'я: ").append(defender.getHealth()).append("\n");
        System.out.println(attacker.getName() + " атакує " + defender.getName() + ", здоров'я: " + defender.getHealth());

        if (!defender.isAlive()) {
            defenderTeam.remove(0);
        }
    }
}