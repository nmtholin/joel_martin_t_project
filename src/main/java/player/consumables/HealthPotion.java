package player.consumables;

import player.Player;

public class HealthPotion implements Consumable {

    // todo change to rarity?
    public enum HealthPotionType {
        LESSER, STANDARD, GREATER, MAJOR
    }

    private int restoreAmount;
    private Player player;
    private String name;

    public HealthPotion(HealthPotionType type, Player player) {
        this.player = player;
        switch (type) {
            case LESSER -> {
                restoreAmount = 30;
                name = "Lesser Health Potion";
            }
            case STANDARD -> {
                restoreAmount = 40;
                name = "Standard Health Potion";
            }
            case GREATER -> {
                restoreAmount = 50;
                name = "Greater Health Potion";
            }
            case MAJOR -> {
                restoreAmount = 60;
                name = "Major Health Potion";
            }
        }
    }

    // for displaying of pickable potion
    public HealthPotion(HealthPotionType type) {
        switch (type) {
            case LESSER -> {
                restoreAmount = 30;
                name = "Lesser Health Potion";
            }
            case STANDARD -> {
                restoreAmount = 40;
                name = "Standard Health Potion";
            }
            case GREATER -> {
                restoreAmount = 50;
                name = "Greater Health Potion";
            }
            case MAJOR -> {
                restoreAmount = 60;
                name = "Major Health Potion";
            }
        }
    }

    public void use() {
        player.restoreHealth(restoreAmount);
    }

    public String getName() {
        return name;
    }

    public int getRestoreAmount() {
        return restoreAmount;
    }
}
