package gymrat;

/**
 * Temporary test class for Stage 1 (Direction, CommandWord,
 * NotEnoughStaminaException). It will be replaced by the real
 * entry point later.
 */
public class Main {

    public static void main(String[] args) {
        testDirection();
        testCommandWord();
        testException();
        testPlayerAndConsumable();
    }

    /** Creates a water bottle as a configured Consumable instance. */
    private static Consumable createWaterBottle() {
        return new Consumable("water", "A cold VUB Basic-Fit water bottle (+30 stamina).", 30);
    }

    /** Tests Direction.fromString with valid and invalid input. */
    private static void testDirection() {
        System.out.println("=== Direction ===");
        System.out.println(Direction.fromString("north"));     // NORTH
        System.out.println(Direction.fromString("NORTH"));     // NORTH
        System.out.println(Direction.fromString("  East  "));  // EAST
        System.out.println(Direction.fromString("nroth"));     // null
        System.out.println(Direction.fromString(""));          // null
        System.out.println(Direction.fromString(null));        // null
    }

    /** Tests CommandWord.fromString with valid and invalid input. */
    private static void testCommandWord() {
        System.out.println("=== CommandWord ===");
        System.out.println(CommandWord.fromString("take"));      // TAKE
        System.out.println(CommandWord.fromString("  GO  "));    // GO
        System.out.println(CommandWord.fromString("asfdsadsad"));// UNKNOWN
        System.out.println(CommandWord.fromString("unknown"));   // UNKNOWN
        System.out.println(CommandWord.fromString(""));          // UNKNOWN
        System.out.println(CommandWord.fromString(null));        // UNKNOWN
    }

    /** Tests that the exception can be thrown and caught with its message. */
    private static void testException() {
        System.out.println("=== NotEnoughStaminaException ===");
        try {
            throw new NotEnoughStaminaException("Not enough stamina!");
        } catch (NotEnoughStaminaException e) {
            System.out.println("Caught: " + e.getMessage());   // Caught: Not enough stamina!
        }
    }

    /** Tests Player stamina adjustments and Consumable usage. */
    private static void testPlayerAndConsumable() {
        System.out.println("=== Player & Consumable ===");
        Player player = new Player();
        System.out.println("Start: " + player.getStamina());       // 70

        player.decreaseStamina(25);
        System.out.println("After -25: " + player.getStamina());   // 45

        Consumable water = createWaterBottle();
        player.addItemToInventory(water);
        water.use(player);                                         // recovers +30 -> 75
        System.out.println("After water: " + player.getStamina()); // 75

        player.increaseStamina(50);
        System.out.println("Capped max: " + player.getStamina());  // 100
    }
}