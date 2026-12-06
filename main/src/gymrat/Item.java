package gymrat;

public abstract class Item {
    private final String name;
    private final String description;

    public Item(String name, String description){
    this.name = name;
    this.description = description;
}
    public String getName() {
    return name;
}
    public String getDescription() {
    return description;
}

/* Java's overriding rules require the superclass contract to permit any checked exception a subclass might throw. */
public abstract void use(Player player) throws NotEnoughStaminaException;
}
