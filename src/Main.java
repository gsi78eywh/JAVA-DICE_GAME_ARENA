
import dicebattlearena.Fighter;
import dicebattlearena.BattleUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Driver program for the Dice Battle Arena.
 * <p>
 * Creates 25 fighters, simulates a battle where fighters take turns
 * rolling dice to attack, and prints a full battle report.
 * Demonstrates overloading, Java API usage, and encapsulation.
 * </p>
 */
public class Main {

    private static final Random RAND = new Random();

    /**
     * Entry point for the arena simulation.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        System.out.println(" DICE BATTLE ARENA:\n");

        ArrayList<Fighter> fighters = new ArrayList<>();
        String[] namePool = {
            "Aldous", "Balmond", "Lapu Lapu", "Thamuz", "Zilong",
            "Ruby", "Argus", "Chou", "Alpha", "Badang"
        };
        for (int i = 0; i < 25; i++) {
            String name = namePool[i % namePool.length] + "#" + (i + 1);
            int hp = 30 + (i * 2) % 40;       
            int atk = 5 + i % 6;       
            fighters.add(new Fighter(name, hp, atk));
        }

        System.out.println("=== INITIAL FIGHTERS ===");
        for (Fighter f : fighters) {
            System.out.println(f);
        }
        System.out.println();

        // Run battle
        FightResult result = runBattle(fighters);

        // Print battle report
        System.out.println("\n BATTLE REPORT :");
        for (String log : result.logs) {
            System.out.println(log);
        }
        System.out.println("\n🏆 WINNER: " + result.winner.getName() + " 🏆");
    }

    /**
     * Runs the main battle loop until one fighter remains.
     *
     * @param fighters the list of all fighters in the arena
     * @return a {@link FightResult} containing the winner and a combat log
     */
    private static FightResult runBattle(ArrayList<Fighter> fighters) {
        List<String> logs = new ArrayList<>();
        int round = 0;
        int styleCounter = 0;  

        while (countAlive(fighters) > 1) {
            round++;
            logs.add(BattleUtils.formatLog(round, "=== NEW ROUND ==="));

          
            List<Fighter> alive = new ArrayList<>();
            for (Fighter f : fighters) {
                if (f.isAlive()) alive.add(f);
            }
            Collections.shuffle(alive);

            // Each living fighter takes one turn
            for (Fighter attacker : alive) {
                if (!attacker.isAlive()) continue;   

                // Pick a random target (different from attacker)
                Fighter target = selectRandomTarget(alive, attacker);
                if (target == null || !target.isAlive()) continue;

                // Determine which overloaded rollAttack version to use
                int rawRoll;
                String styleDesc;
                int style = styleCounter % 3;
                styleCounter++;

                switch (style) {
                    case 0:
                        rawRoll = BattleUtils.rollAttack();
                        styleDesc = "Basic (1d6)";
                        break;
                    case 1:
                        rawRoll = BattleUtils.rollAttack(attacker.getAttackPower());
                        styleDesc = "Bonus +" + attacker.getAttackPower();
                        break;
                    default:
                        String weapon = attacker.getName().contains("Knight") ? "Sword" : "Dagger";
                        int bonus = attacker.getAttackPower() / 2;
                        rawRoll = BattleUtils.rollAttack(weapon, bonus);
                        styleDesc = weapon + " +" + bonus;
                        break;
                }

                int damage = rawRoll + attacker.getAttackPower();
                int oldHp = target.getHp();
                target.takeDamage(damage);  

                logs.add(BattleUtils.formatLog(attacker.getName(), target.getName(), damage)
                        + " [" + styleDesc + ", roll=" + rawRoll + "]");
                logs.add(String.format("  %s HP: %d → %d", target.getName(), oldHp, target.getHp()));

                if (!target.isAlive()) {
                    logs.add("[ELIMINATED] " + target.getName() + " has been eliminated!");
                }
            }
        }

        // Find the last survivor
        Fighter winner = null;
        for (Fighter f : fighters) {
            if (f.isAlive()) { winner = f; break; }
        }
        return new FightResult(winner, logs);
    }

    /**
     * Counts how many fighters are still alive.
     *
     * @param fighters the complete roster
     * @return the number of alive fighters
     */
    private static int countAlive(ArrayList<Fighter> fighters) {
        int count = 0;
        for (Fighter f : fighters) {
            if (f.isAlive()) count++;
        }
        return count;
    }

    /**
     * Selects a random target that is alive and not the attacker.
     *
     * @param alive    list of currently living fighters
     * @param attacker the fighter who is taking the turn
     * @return a randomly chosen target, or null if none are available
     */
    private static Fighter selectRandomTarget(List<Fighter> alive, Fighter attacker) {
        List<Fighter> candidates = new ArrayList<>();
        for (Fighter f : alive) {
            if (f != attacker && f.isAlive()) candidates.add(f);
        }
        if (candidates.isEmpty()) return null;
        return candidates.get(RAND.nextInt(candidates.size()));
    }

    private static class FightResult {
        Fighter winner;
        List<String> logs;

        FightResult(Fighter winner, List<String> logs) {
            this.winner = winner;
            this.logs = logs;
        }
    }
}