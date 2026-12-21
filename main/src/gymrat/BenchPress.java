package gymrat;

public class BenchPress extends StationaryEquipment implements WeightEquipment {

    /** Current weight of the bench press in Kgs */
    private int weightLevel;

    /**
     * Instantiates a new BenchPress.
     *
     * @param weightLevel the weight level
     */
    public BenchPress(int weightLevel) {
        super("benchpress", "A flat bench press rack bolted to the floor to train your chest muscles.");
        setWeightLevel(weightLevel);
    }

    /**
     * Returns the current weight of bench press in Kgs.
     *
     * @return the weight level in kg
     */
    @Override
    public int getWeightLevel() {
        return weightLevel;
    }

    /**
     * Updates the bench press weight.
     *
     * @param weightLevel the new weight must be between 20 and 180 Kg
     * @throws IllegalArgumentException if weightLevel is outside valid weight range
     */
    @Override
    public void setWeightLevel(int weightLevel) {
        if (weightLevel < 20 || weightLevel > 180) {
            throw new IllegalArgumentException("Bench press weight must be between 20 and 180 kg.");
        }
        this.weightLevel = weightLevel;
    }

    /**
     * Performs a bench press set if the player has enough stamina.
     *
     * @param player the player using the bench press
     * @throws NotEnoughStaminaException if the player lacks the required stamina
     */
    @Override
    public void use(Player player) throws NotEnoughStaminaException {
        int requiredStamina = Math.max(15, (weightLevel * 2) / 5); // logic of using 40% of weight was designed with the help of AI
        if (player.getStamina() < requiredStamina) {
            throw new NotEnoughStaminaException(
                    "Wait, right now " + weightLevel + "kg bench press is too much for you! "
                            + "You need stamina level of : " + requiredStamina + ", your current stamina: " + player.getStamina() + "\n"
                            + "Tip: Drink water or get motivation from your bro :D. Try 'use water' or 'interact gymbro' to recover stamina."
            );
        }
        player.decreaseStamina(requiredStamina);
        System.out.println("Clean set with the " + weightLevel + "kg bench press! "
                + "Stamina -" + requiredStamina + " (Remaining: " + player.getStamina() + ")");
        // Implemented Encapsulation here as calling the player class method to update a private variable
    }
}