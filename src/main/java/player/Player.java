package player;

import enemy.Boss;
import enemy.Enemy;
import enemy.NormalEnemy;
import player.consumables.HealthPotion;
import player.consumables.ResourcePotion;
import player.equipment.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Base class for a player.
 */
public abstract class Player {

    private final String name;
    private int healthPoints;
    private int maxHealthPoints;
    private final int startMaxHealthPoints;
    private int resourcePoints;
    private int maxResourcePoints;
    private final int startMaxResource;
    private Weapon weapon;
    private Armor armor;
    private int normalKills;
    private int bossKills;
    private final List<HealthPotion> healthPotions;
    private final List<ResourcePotion> resourcePotions;

    public Player(String name) {
        Objects.requireNonNull(name);
        this.name = name;
        healthPoints = 100;
        maxHealthPoints = 100;
        startMaxHealthPoints = 100;
        resourcePoints = 100;
        maxResourcePoints = 100;
        startMaxResource = 100;
        healthPotions = new ArrayList<>();
        resourcePotions = new ArrayList<>();
    }

    /**
     * Restores player health points by a specified amount.
     *
     * @param amount Amount of health to restore.
     */
    public void restoreHealth(int amount) {
        healthPoints = Math.min(maxHealthPoints, healthPoints + amount);
    }

    /**
     * Restores player resource points by a specified amount.
     *
     * @param amount Amount of resource to restore.
     */
    public void restoreResource(int amount) {
        resourcePoints = Math.min(maxResourcePoints, resourcePoints + amount);
    }

    /**
     * Decreases player health points by a specified amount.
     *
     * @param damage Amount of health to decrease.
     */
    public void takeDamage(int damage) {
        healthPoints = Math.max(0, healthPoints - damage);
    }

    /**
     * Checks if players health points is above 0. If true, return true else return false.
     *
     * @return true if players health is above 0 else false.
     */
    public boolean isAlive() {
        return healthPoints > 0;
    }

    public String getName() {
        return name;
    }

    public int getHealthPoints() {
        return healthPoints;
    }

    public int getMaxHealthPoints() {
        return maxHealthPoints;
    }

    public int getResourcePoints() {
        return resourcePoints;
    }

    public int getMaxResourcePoints() {
        return maxResourcePoints;
    }

    /**
     * Decreases player resource points by specified amount. Used for when player casts a spell.
     *
     * @param amount Amount to decrease resource by.
     */
    public void decreaseResource(int amount) {
        resourcePoints -= amount;
    }

    public int getNormalKills() {
        return normalKills;
    }

    public int getBossKills() {
        return bossKills;
    }

    /**
     * Increments players {@code normalKills} or {@code bossKills} attributes by 1, depending on if the enemy is normal or a boss.
     *
     * @param enemy The enemy that was killed.
     */
    public void incrementKills(Enemy enemy) {
        if (enemy == null) {
            throw new NullPointerException();
        }
        if (enemy instanceof Boss) {
            bossKills++;
        } else if (enemy instanceof NormalEnemy) {
            normalKills++;
        }
    }

    public Weapon getWeapon() {
        return weapon;
    }

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    public Armor getArmor() {
        return armor;
    }

    public void setArmor(Armor armor) {
        this.armor = armor;
        maxHealthPoints = startMaxHealthPoints + armor.getHealthIncrease();
        maxResourcePoints = startMaxResource + armor.getResourceIncrease();
    }

    public String getImage() {
        return null;
    }

    public String getOffensiveCastImage() {
        return null;
    }

    /**
     * Adds a health potion to the players {@code healthPotions} list.
     *
     * @param healthPotion The health potion to add to the list.
     */
    public void addHealthPotion(HealthPotion healthPotion) {
        healthPotions.add(healthPotion);
    }

    public List<HealthPotion> getHealthPotions() {
        return healthPotions;
    }

    /**
     * Adds a resource potion to the players {@code resourcePotions} list.
     *
     * @param resourcePotion The resource potion to add to the list.
     */
    public void addResourcePotion(ResourcePotion resourcePotion) {
        resourcePotions.add(resourcePotion);
    }

    public List<ResourcePotion> getResourcePotions() {
        return resourcePotions;
    }

}
