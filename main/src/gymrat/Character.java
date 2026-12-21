package gymrat;

public abstract class Character {

    /** Name of the NPC: Non Player Character (In this project, they're Instructor and Gymbro) */
    private final String name;

    /** Description of the NPC */
    private final String description;

    /**
     * Instantiates a new Character.
     *
     * @param name        the command line/terminal name
     * @param description the description
     */
    public Character(String name, String description) {
        this.name = name;
        this.description = description;
    }

    /**
     * Returns the character's name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the character's description.
     *
     * @return the description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Executes interaction behavior with the player using an abstract class
     *
     * @param player the player interacting with the character
     */
    public abstract void interact(Player player);
}