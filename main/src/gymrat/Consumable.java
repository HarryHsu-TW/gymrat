package gymrat;

public class Consumable extends PortableItem
{
    /** Stamina restored upon consumption. */
    private final int staminaRestoreValue;


    /**
     * Instantiates a new Consumable.
     *
     * @param name                the name
     * @param description         the description
     * @param staminaRestoreValue the stamina restore value
     */
    public Consumable(String name, String description, int staminaRestoreValue) {
        super(name, description);
        this.staminaRestoreValue = staminaRestoreValue;
    }

    /**
     * Restores the player's stamina and removes this item from their inventory.
     *
     * @param player the player consuming the item
     */
    @Override
    public void use(Player player) {
        player.increaseStamina(staminaRestoreValue);
        player.removeItemFromInventory(this);
        System.out.println("You consume the " + getName() + " and recover +"
                + staminaRestoreValue + " stamina! (Current stamina: " + player.getStamina() + ")");
    }
}
