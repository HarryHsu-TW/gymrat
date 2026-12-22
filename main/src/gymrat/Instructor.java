package gymrat;

public class Instructor extends Character {

    /**
     * Instantiates a new Instructor.
     */
    public Instructor() {
        super("instructor", "A certified Basic-Fit Trainer.");
    }

    /**
     * Gives some advice and guidelines to the player
     *
     * @param player the player interacting with the instructor
     */
    @Override
    public void interact(Player player) {
        System.out.println("[Instructor]: \"Welcome to VUB Basic-Fit! Keep your back straight and brace your core.\"");
        System.out.println("[Instructor]: \"Pace yourself, drink water, and use 'help' anytime to check commands.\"");

        // need to implement the help command later in the main class
    }
}