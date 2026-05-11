package dicebattlearena;

/**
 * Represents a fighter in the Dice Battle Arena.
 * <p>
 * Each fighter has a name, hit points (HP), and attack power.
 * Fighters can take damage, and their HP cannot drop below 0.
 * The class demonstrates proper encapsulation with private fields
 * and public getters.
 * </p>
 */
public class Fighter {
    private String name;
    private int hp;
    private int attackPower;

  
    public Fighter(String name, int hp, int attackPower) {
        this.name = name;
        this.hp = hp;
        this.attackPower = attackPower;
    }

    public String getName() { return name; }

   
    public int getHp() { return hp; }

   
    public int getAttackPower() { return attackPower; }

    /**
     * Reduces HP by the given damage to a minimum of 0.
     * Uses {@link Math#max(int, int)} from the Java API.
     *
     * @param damage amount of damage to apply
     * @return the remaining HP after damage
     */
    public int takeDamage(int damage) {
        hp = Math.max(0, hp - damage);
        return hp;
    }

    /**
     * @return true if the fighter has more than 0 HP
     */
    public boolean isAlive() { return hp > 0; }

    /**
     * Returns a String representation of the fighter's status.
     * Uses {@link String#format(String, Object...)} from the Java API.
     *
     * @return formatted string,"Knight [HP: 50, ATK: 7]"
     */
    @Override
    public String toString() {
        return String.format("%s [HP: %d, ATK: %d]", name, hp, attackPower);
    }
}