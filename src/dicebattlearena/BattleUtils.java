package dicebattlearena;

import java.util.Random;

/**
 * Utility class for battle calculations and combat logging.
 * <p>
 * Demonstrates method overloading with multiple signatures
 * for rolling attacks and formatting log messages.
 * Uses {@link Random} from the Java API for dice rolls.
 * </p>
 */
public class BattleUtils {

    private static final Random RAND = new Random();

   
    public static int rollAttack() {
        return RAND.nextInt(6) + 1;              
    }

    public static int rollAttack(int bonus) {
        return rollAttack() + bonus;
    }

    /**
     * @param weapon the weapon name ("Dagger", "Sword", etc.)
     * @param bonus  extra damage to add
     * @return total attack roll for the chosen weapon plus bonus
     */
    public static int rollAttack(String weapon, int bonus) {
        int dice;
        switch (weapon) {
            case "Dagger":
                dice = RAND.nextInt(4) + 1;       
                break;
            case "Sword":
                dice = RAND.nextInt(8) + 1;    
                break;
            default:
                dice = rollAttack();          
                break;
        }
        return dice + bonus;
    }

    /**
     * @param round the current round number
     * @param event description of the event
     * @return formatted string like "[Round 3] === NEW ROUND ==="
     */
    public static String formatLog(int round, String event) {
        return String.format("[Round %d] %s", round, event);
    }

    /**
     * @param attacker name of the attacker
     * @param damage   amount of damage dealt
     * @return formatted string like "Goblin deals 5 damage!"
     */
    public static String formatLog(String attacker, int damage) {
        return String.format("%s deals %d damage!", attacker, damage);
    }

    /**
     * @param attacker name of the attacker
     * @param target   name of the target
     * @param damage   amount of damage dealt
     * @return formatted string like "Goblin hits Orc for 5 damage!"
     */
    public static String formatLog(String attacker, String target, int damage) {
        return String.format("%s hits %s for %d damage!", attacker, target, damage);
    }
}