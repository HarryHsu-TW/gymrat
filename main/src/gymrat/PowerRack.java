package gymrat;

public class PowerRack extends StationaryEquipment implements WeightEquipment {

    /** Current weight of the power rack in Kgs */
    private int weightLevel;

    /**
     * Instantiates a new PowerRack.
     *
     * @param weightLevel the weight level
     */
    public PowerRack(int weightLevel) {
        super("powerrack", "A steel power rack with safety bars for your powerful squats.");
        setWeightLevel(weightLevel);
    }

    /**
     * Returns the current weight of power rack in Kgs.
     *
     * @return the weight level in kg
     */
    @Override
    public int getWeightLevel() {
        return weightLevel;
    }

    /**
     * Updates the power rack weight.
     *
     * @param weightLevel the new weight must be between 20 and 250 Kg
     * @throws IllegalArgumentException if weightLevel is outside valid weight range
     */
    @Override
    public void setWeightLevel(int weightLevel) {
        if (weightLevel < 20 || weightLevel > 250) {
            throw new IllegalArgumentException("Power rack weight must be between 20 and 250 kg.");
        }
        this.weightLevel = weightLevel;
    }

    /**
     * Performs a squat set in the power rack if the player has enough stamina.
     *
     * @param player the player using the power rack
     * @throws NotEnoughStaminaException if the player lacks the required stamina
     */
    @Override
    public void use(Player player) throws NotEnoughStaminaException {
        int requiredStamina = Math.max(20, (weightLevel * 2) / 5); // logic of using 40% of weight was designed with the help of AI
        if (player.getStamina() < requiredStamina) {
            throw new NotEnoughStaminaException(
                    "Wait, right now " + weightLevel + "kg power rack is too much for you! "
                            + "You need stamina level of : " + requiredStamina + ", your current stamina: " + player.getStamina() + "\n"
                            + "Tip: Drink water or get motivation from your bro :D. Try 'use water' or 'interact gymbro' to recover stamina."
            );
        }
        player.decreaseStamina(requiredStamina);
        System.out.println("Clean set with the " + weightLevel + "kg power rack! "
                + "Stamina -" + requiredStamina + " (Remaining: " + player.getStamina() + ")");
        // Implemented Encapsulation here as calling the player class method to update a private variable
    }
}