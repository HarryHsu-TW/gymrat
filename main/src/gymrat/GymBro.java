package gymrat;

import java.util.Random;

public class GymBro extends Character {

    /** Collection motivational lines to use it randomly to push the player*/
    private final String[] quotes;

    /** Random generator for selecting a line */
    private final Random random;

    /**
     * Instantiates a new GymBro.
     */
    public GymBro() {
        super("gymbro", "A lifter wearing a tank top and headphones.");
        this.quotes = new String[] {
                "\"Keep going, you got this.\"",
                "\"Breath properly and finish the set, YOU CAN DO IT!.\"",
                "\"Be strong to defeat yourself bro.\"",
                "\"Stay consistent, one proper rep at a time.\""
        };
        this.random = new Random();
    }

    /**
     * Prints a random motivational line and restores player stamina.
     *
     * @param player the player receiving motivation
     */
    @Override
    public void interact(Player player) {
        String quote = quotes[random.nextInt(quotes.length)];
        player.increaseStamina(33);
        System.out.println("[GymBro]: " + quote);
        System.out.println("Stamina +33 (Current stamina: " + player.getStamina() + ")");

    }
}