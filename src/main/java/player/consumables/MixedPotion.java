package player.consumables;

import player.PlayerClass;

public class MixedPotion implements Consumable {

    public enum MixedPotionType {
        LESSER, STANDARD, GREATER, MAJOR
    }

    private int restoreAmount;
    private PlayerClass player;
    private String name;

    public void use() {

    }

    public String getName() {
        return name;
    }

    public int getRestoreAmount() {
        return restoreAmount;
    }

}
