package player.consumables;

import player.PlayerClass;

public class HealthPotion implements Consumable {

    public enum HealthPotionType {
        LESSER, STANDARD, GREATER, MAJOR
    }

    private int restoreAmount;
    private PlayerClass player;
    private String name;

    public HealthPotion(HealthPotionType type, PlayerClass player) {
        this.player = player;
        switch (type) {
            case LESSER -> {
                restoreAmount = 20;
                name = "Lesser Health Potion";
            }
            case STANDARD -> {
                restoreAmount = 30;
                name = "Standard Health Potion";
            }
            case GREATER -> {
                restoreAmount = 40;
                name = "Greater Health Potion";
            }
            case MAJOR -> {
                restoreAmount = 50;
                name = "Major Health Potion";
            }
        }
    }

    public HealthPotion(HealthPotionType type) {
        switch (type) {
            case LESSER -> {
                restoreAmount = 20;
                name = "Lesser Health Potion";
            }
            case STANDARD -> {
                restoreAmount = 30;
                name = "Standard Health Potion";
            }
            case GREATER -> {
                restoreAmount = 40;
                name = "Greater Health Potion";
            }
            case MAJOR -> {
                restoreAmount = 50;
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
