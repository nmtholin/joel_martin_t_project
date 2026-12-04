package player.consumables;

import player.Player;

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
