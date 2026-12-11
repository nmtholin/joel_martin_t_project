package player.consumables;

import player.Player;

/**
 * A resource potion that can restore the player's resource. Has different types that restore different amounts of resource.
 */
public class ResourcePotion implements Consumable {

    public enum ResourcePotionType {
        LESSER, STANDARD, GREATER, MAJOR
    }

    private int restoreAmount;
    private Player player;
    private String name;

    public ResourcePotion(ResourcePotionType type, Player player) {
        this.player = player;
        switch (type) {
            case LESSER -> {
                restoreAmount = 30;
                name = "Lesser Resource Potion";
            }
            case STANDARD -> {
                restoreAmount = 40;
                name = "Standard Resource Potion";
            }
            case GREATER -> {
                restoreAmount = 50;
                name = "Greater Resource Potion";
            }
            case MAJOR -> {
                restoreAmount = 60;
                name = "Major Resource Potion";
            }
        }
    }

    // for displaying of pickable potion
    public ResourcePotion(ResourcePotionType type) {
        switch (type) {
            case LESSER -> {
                restoreAmount = 30;
                name = "Lesser Resource Potion";
            }
            case STANDARD -> {
                restoreAmount = 40;
                name = "Standard Resource Potion";
            }
            case GREATER -> {
                restoreAmount = 50;
                name = "Greater Resource Potion";
            }
            case MAJOR -> {
                restoreAmount = 60;
                name = "Major Resource Potion";
            }
        }
    }

    /**
     * Calls the player's {@code restoreResource} method. Sends the potions {@code restoreAmount} as argument.
     */
    public void use() {
        player.restoreResource(restoreAmount);
    }

    public String getName() {
        return name;
    }

    public int getRestoreAmount() {
        return restoreAmount;
    }
}
