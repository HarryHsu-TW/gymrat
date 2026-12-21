package gymrat;

public class Dumbbell extends PortableItem implements WeightEquipment {

    /** Current weight of the dumbbell in Kgs */
    private int weightLevel;


    /**
     * Instantiates a new Dumbbell.
     *
     * @param weightLevel the weight level
     */
    public Dumbbell(int weightLevel) {
        super("dumbbell", "Adjustable weight dumbbell for flexing your biceps pretty soon ;) ");
        setWeightLevel(weightLevel);
    }

    /**
     * Returns the current weight of dumbbell in Kgs .
     *
     * @return the weight level in kg
     */
    @Override
    public int getWeightLevel() {
        return weightLevel;
    }

    /**
     * Updates the dumbbell weight.
     *
     * @param weightLevel the new weight must be between 2 and 50 Kg
     * @throws IllegalArgumentException if weightLevel is outside valid weight range
     */
    @Override
    public void setWeightLevel(int weightLevel) {
        if (weightLevel < 2 || weightLevel > 50) {
            throw new IllegalArgumentException("Dumbbell weight must be between 2 and 50 kg.");
        }
        this.weightLevel = weightLevel;
    }

    /**
     * Performs a curl set with the dumbbell if the player has enough stamina.
     *
     * @param player the player using the dumbbell
     * @throws NotEnoughStaminaException if the player lacks the required stamina
     */
    @Override
    public void use(Player player) throws NotEnoughStaminaException {
        int requiredStamina = Math.max(5, (weightLevel * 2) / 5); //logic of using 40% of weight was designed weight he helo of AI
        if (player.getStamina() < requiredStamina) {
            throw new NotEnoughStaminaException(
                    "Wait, right now" + weightLevel + "kg dumbbell is too much for you! "
                            + "You need stamina level of : " + requiredStamina + ", but :) , your current stamina: " + player.getStamina() +")\n"
                            + "Tip: Drink water or get motivation from your bro :D.  Try 'use water' or 'interact gymbro' to recover stamina."
            );
        }
        player.decreaseStamina(requiredStamina);
        System.out.println("Clean set with the " + weightLevel + "kg dumbbell! "
                + "Stamina -" + requiredStamina + " (Remaining: " + player.getStamina() + ")");
        // Implemented Encapsulation here as calling the player class method to update a private variable
    }
}