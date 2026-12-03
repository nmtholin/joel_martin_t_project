package player.consumables;

import player.PlayerClass;

public class ResourcePotion implements Consumable {

    public enum ResourcePotionType {
        LESSER, STANDARD, GREATER, MAJOR
    }

    private int restoreAmount;
    private PlayerClass player;
    private String name;

    public ResourcePotion(ResourcePotionType type, PlayerClass player) {
        this.player = player;
        switch (type) {
            case LESSER -> {
                restoreAmount = 20;
                name = "Lesser Resource Potion";
            }
            case STANDARD -> {
                restoreAmount = 30;
                name = "Standard Resource Potion";
            }
            case GREATER -> {
                restoreAmount = 40;
                name = "Greater Resource Potion";
            }
            case MAJOR -> {
                restoreAmount = 50;
                name = "Major Resource Potion";
            }
        }
    }

    public ResourcePotion(ResourcePotionType type) {
        switch (type) {
            case LESSER -> {
                restoreAmount = 20;
                name = "Lesser Resource Potion";
            }
            case STANDARD -> {
                restoreAmount = 30;
                name = "Standard Resource Potion";
            }
            case GREATER -> {
                restoreAmount = 40;
                name = "Greater Resource Potion";
            }
            case MAJOR -> {
                restoreAmount = 50;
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
