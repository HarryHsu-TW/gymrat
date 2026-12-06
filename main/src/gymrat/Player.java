package gymrat;
import java.util.ArrayList;

/**
 * Temporary Player class for stamina and inventory.
 * Location movement will be added once Location.java is implemented.
 */
public class Player {


    private static final int MAX_STAMINA = 100;
    private final ArrayList<Item> inventory;
    private int stamina;

    public Player() {
        this.inventory = new ArrayList<>();
        this.stamina = 70; //default starting stamina 70 while max stamina is 100
    }

    public void increaseStamina(int amount) {
        stamina = Math.min(MAX_STAMINA, stamina + amount);
    }

    public void decreaseStamina(int amount) {
        stamina = Math.max(0, stamina - amount);
    }

    public void addItemToInventory(Item item) {
        if (item instanceof PortableItem) {
            inventory.add(item);
        }
    }

    public void removeItemFromInventory(Item item) {
        inventory.remove(item);
    }

    public int getStamina() {
        return stamina;
    }


}
