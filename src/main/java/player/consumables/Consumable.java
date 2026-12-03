package player.consumables;

public interface Consumable {
    void use();
    String getName();
    int getRestoreAmount();
}
