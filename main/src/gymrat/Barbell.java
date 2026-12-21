package gymrat;

public class Barbell extends PortableItem implements WeightEquipment {

    /** Current weight of the barbell in Kgs */
    private int weightLevel;

    /**
     * Instantiates a new Barbell.
     *
     * @param weightLevel the weight level
     */
    public Barbell(int weightLevel) {
        super("barbell", "A straight steel barbell loaded with weight plates for a range of workouts.");
        setWeightLevel(weightLevel);
    }

    /**
     * Returns the current weight of barbell in Kgs.
     *
     * @return the weight level in kg
     */
    @Override
    public int getWeightLevel() {
        return weightLevel;
    }

    /**
     * Updates the barbell weight.
     *
     * @param weightLevel the new weight must be between 10 and 140 Kg
     * @throws IllegalArgumentException if weightLevel is outside valid weight range
     */
    @Override
    public void setWeightLevel(int weightLevel) {
        if (weightLevel < 10 || weightLevel > 140) {
            throw new IllegalArgumentException("Barbell weight must be between 10 and 140 kg.");
        }
        this.weightLevel = weightLevel;
    }

    /**
     * Performs a lift set with the barbell if the player has enough stamina.
     *
     * @param player the player using the barbell
     * @throws NotEnoughStaminaException if the player lacks the required stamina
     */
    @Override
    public void use(Player player) throws NotEnoughStaminaException {
        int requiredStamina = Math.max(10, (weightLevel * 2) / 5); // logic of using 40% of weight was designed with the help of AI
        if (player.getStamina() < requiredStamina) {
            throw new NotEnoughStaminaException(
                    "Wait, right now " + weightLevel + "kg barbell is too much for you! "
                            + "You need stamina level of : " + requiredStamina + ", your current stamina: " + player.getStamina() + "\n"
                            + "Tip: Drink water or get motivation from your bro :D. Try 'use water' or 'interact gymbro' to recover stamina."
            );
        }
        player.decreaseStamina(requiredStamina);
        System.out.println("Clean set with the " + weightLevel + "kg barbell! "
                + "Stamina -" + requiredStamina + " (Remaining: " + player.getStamina() + ")");
        // Implemented Encapsulation here as calling the player class method to update a private variable
    }
}