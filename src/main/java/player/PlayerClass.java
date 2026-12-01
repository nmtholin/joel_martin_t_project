package player;

import enemy.Boss;
import enemy.Enemy;
import enemy.NormalEnemy;
import player.abilities.Ability;
import player.equipment.*;

import java.util.Objects;

public class PlayerClass {

    public enum ClassType {
        WARRIOR, MAGE
    }

    private final String name;
    private int healthPoints;
    private int maxHealth;
    private int damageReduction;
    private int resourcePoints;
    private int maxResourcePoints;
    private Weapon weapon;
    private Armor armor;
    private int normalKills;
    private int bossKills;
    private final ClassType classType;

    public PlayerClass(String name, ClassType classType) {
        Objects.requireNonNull(name);
        this.classType = classType;
        this.name = name;
        healthPoints = 100;
        maxHealth = 100;
        resourcePoints = 100;
        maxResourcePoints = 100;
        damageReduction = 0;
    }

    public void recoverHealth() {
        healthPoints = (int) (healthPoints + healthPoints * 1.2);
    }

    public void recoverResource() {
        resourcePoints = (int) (resourcePoints + resourcePoints * 1.2);
    }

    public void takeDamage(int damage) {
        healthPoints -= damage;
    }

    public void spendResource(int amount) {
        resourcePoints -= amount;
    }

    public boolean isAlive() {
        return healthPoints > 0;
    }

    public void godMode() {
        healthPoints = 10000;
    }

    public String getName() {
        return name;
    }

    public int getHealthPoints() {
        return healthPoints;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getResourcePoints() {
        return resourcePoints;
    }

    public int getMaxResourcePoints() {
        return maxResourcePoints;
    }

    public void decreaseResource(int amount) {
        resourcePoints -= amount;
    }

    public Ability getOffensiveAbility() {
        return null;
    }

    public Ability getDefensiveAbility() {
        return null;
    }

    public int getNormalKills() {
        return normalKills;
    }

    public int getBossKills() {
        return bossKills;
    }

    public void incrementKills(Enemy enemy) {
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

    public ClassType getClassType() {
        return classType;
    }

    public String getImage() {
        return null;
    }

    public String getOffensiveIcon() {
        return null;
    }

    public String getOffensiveCastImage() {
        return null;
    }

    public String getDefensiveIcon() {
        return null;
    }

    public void setDamageReduction(int amount) {
        damageReduction = amount;
    }
}
