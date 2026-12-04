import enemy.Enemy;
import enemy.EnemyGenerator;
import io.javalin.Javalin;
import player.Mage;
import player.consumables.HealthPotion;
import player.consumables.ResourcePotion;
import player.equipment.Armor;
import player.equipment.ItemGenerator;
import player.equipment.Weapon;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class App {

    private static Mage player;
    private static Enemy enemy;
    private static int level = 1;
    private static int enemiesKilled = 0;
    private final static HealthPotion.HealthPotionType lesserHealthPotion = HealthPotion.HealthPotionType.LESSER;
    private final static HealthPotion.HealthPotionType standardHealthPotion = HealthPotion.HealthPotionType.STANDARD;
    private final static HealthPotion.HealthPotionType greaterHealthPotion = HealthPotion.HealthPotionType.GREATER;
    private final static HealthPotion.HealthPotionType majorHealthPotion = HealthPotion.HealthPotionType.MAJOR;
    private final static ResourcePotion.ResourcePotionType lesserResourcePotion = ResourcePotion.ResourcePotionType.LESSER;
    private final static ResourcePotion.ResourcePotionType standardResourcePotion = ResourcePotion.ResourcePotionType.STANDARD;
    private final static ResourcePotion.ResourcePotionType greaterResourcePotion = ResourcePotion.ResourcePotionType.GREATER;
    private final static ResourcePotion.ResourcePotionType majorResourcePotion = ResourcePotion.ResourcePotionType.MAJOR;
    private final static Armor.Rarity commonArmor = Armor.Rarity.COMMON;
    private final static Armor.Rarity uncommonArmor = Armor.Rarity.UNCOMMON;
    private final static Armor.Rarity rareArmor = Armor.Rarity.RARE;
    private final static Armor.Rarity legendaryArmor = Armor.Rarity.LEGENDARY;
    private final static Weapon.Rarity commonWeapon = Weapon.Rarity.COMMON;
    private final static Weapon.Rarity uncommonWeapon = Weapon.Rarity.UNCOMMON;
    private final static Weapon.Rarity rareWeapon = Weapon.Rarity.RARE;
    private final static Weapon.Rarity legendaryWeapon = Weapon.Rarity.LEGENDARY;

    @SuppressWarnings("unchecked")
    public static void main() {

        Javalin app = Javalin.create(config -> {
            config.staticFiles.add("/public");
        }).start(1337);

        app.post("/newEnemy", context -> {
            enemy = EnemyGenerator.create(level, enemiesKilled);
            player.restoreHealth(5);
            player.restoreResource(5);
            context.json(enemyInfo());
        });

        app.post("/createCharacter", context -> {
            Map<String, String> body = context.bodyAsClass(Map.class);
            String name = body.get("name");
            player = new Mage(name);

        });

        app.post("/loot", context -> {
            context.json(postLoot(context.body()));
        });

        app.post("/chosenLoot", context -> {
            System.out.println(context.body());
            try {
                String[] result = context.body().split(",");
                switch (result[0]) {
                    case "weapon" -> {
                        Weapon weapon = new Weapon(Weapon.Rarity.valueOf(result[1]));
                        player.setWeapon(weapon);
                        context.json(Map.of());
                    }
                    case "armor" -> {
                        Armor armor = new Armor(Armor.Rarity.valueOf(result[1]));
                        player.setArmor(armor);
                        player.restoreHealth(armor.getHealthIncrease());
                        player.restoreResource(armor.getResourceIncrease());
                        context.json(Map.of());
                    }
                    case "healthPotion" -> {
                        System.out.println("hello");
                        HealthPotion healthPotion;
                        switch (level) {
                            case 1 -> {
                                healthPotion = new HealthPotion(lesserHealthPotion, player);
                            }
                            case 2 -> {
                                healthPotion = new HealthPotion(standardHealthPotion, player);
                            }
                            case 3 -> {
                                healthPotion = new HealthPotion(greaterHealthPotion, player);
                            }
                            default -> {
                                healthPotion = new HealthPotion(majorHealthPotion, player);
                            }
                        }
                        player.addHealthPotion(healthPotion);
                        context.json(Map.of());
                    }
                    case "resourcePotion" -> {
                        ResourcePotion resourcePotion;
                        switch (level) {
                            case 1 -> {
                                resourcePotion = new ResourcePotion(lesserResourcePotion, player);
                            }
                            case 2 -> {
                                resourcePotion = new ResourcePotion(standardResourcePotion, player);
                            }
                            case 3 -> {
                                resourcePotion = new ResourcePotion(greaterResourcePotion, player);
                            }
                            default -> {
                                resourcePotion = new ResourcePotion(majorResourcePotion, player);
                            }
                        }
                        player.addResourcePotion(resourcePotion);
                        context.json(Map.of());
                    }

                }
            } catch (Exception _) {
            }
        });

        app.post("/player", context -> {
            context.json(playerInfo());
        });

        app.post("/background", context -> {
            String imgPath = Images.backgrounds[level];
            context.json(Map.of("bgImg", imgPath));
        });

        app.post("/updatePlayerHealth", context -> {
            context.json(Map.of(
                    "isAlive", String.valueOf(player.isAlive()),
                    "currentHealth", player.getHealthPoints(),
                    "maxHealth", player.getMaxHealth()));
        });

        app.post("/updateResource", context -> {
            context.json(Map.of(
                    "currentResource", player.getResourcePoints(),
                    "maxResource", player.getMaxResourcePoints()));
        });

        app.post("/updatePlayerArmor", context -> {
            Armor armor = player.getArmor();
            context.json(Map.of(
                    "name", armor.getName(),
                    "rarity", armor.getRarity().name().toLowerCase(),
                    "healthIncrease", String.valueOf(armor.getHealthIncrease()),
                    "resourceIncrease", String.valueOf(armor.getResourceIncrease())));
        });

        app.post("/updatePlayerWeapon", context -> {
            Weapon weapon = player.getWeapon();
            context.json(Map.of(
                    "name", weapon.getName(),
                    "rarity", weapon.getRarity().name().toLowerCase(),
                    "minDamage", String.valueOf(weapon.getMinDamage()),
                    "maxDamage", String.valueOf(weapon.getMaxDamage())));
        });

        app.post("/updatePlayerPotions", context -> {
            List<HealthPotion> healthPotionList = player.getHealthPotions();
            Map<String, Integer> healthPotionMap = new HashMap<>();
            if (!healthPotionList.isEmpty()) {
                healthPotionList.forEach(healthPotion -> {
                    healthPotionMap.merge(healthPotion.getName(), 1, Integer::sum);
                });
            }

            List<ResourcePotion> resourcePotionList = player.getResourcePotions();
            Map<String, Integer> resourcePotionMap = new HashMap<>();

            if (!resourcePotionList.isEmpty()) {
                resourcePotionList.forEach(resourcePotion -> {
                    resourcePotionMap.merge(resourcePotion.getName(), 1, Integer::sum);
                });
            }

            context.json(Map.of(
                    "healthPotions", healthPotionMap,
                    "resourcePotions", resourcePotionMap));
        });

        app.post("/updateEnemyHealth", context -> {
            context.json(Map.of(
                    "isAlive", String.valueOf(enemy.isAlive()),
                    "currentHealth", enemy.getHp(),
                    "maxHealth", enemy.getMaxHp()));
        });

        app.post("/updateRunInfo", context -> {
            context.json(Map.of(
                    "level", String.valueOf(level),
                    "kills", String.valueOf(enemiesKilled)));
        });

        app.post("/playerAction", context -> {
            Map<String, String> body = context.bodyAsClass(Map.class);
            String result = body.get("action");
            switch (result) {
                case "offensive" -> {
                    int damage = Combat.playerAttack(enemy);
                    context.json(Map.of(
                            "damage", damage,
                            "spell", player.getFireball().getName(),
                            "image", player.getOffensiveCastImage()));
                }
                case "forfeit" -> {
                    // todo
                }
            }
        });

        app.post("/usePotion", context -> {
            String potion = context.body();

            List<HealthPotion> healthPotionsList = player.getHealthPotions();
            for (HealthPotion healthPotion : healthPotionsList) {
                if (healthPotion.getName().equals(potion)) {
                    healthPotion.use();
                    healthPotionsList.remove(healthPotion);
                    break;
                }
            }

            List<ResourcePotion> resourcePotionsList = player.getResourcePotions();
            for (ResourcePotion resourcePotion : resourcePotionsList) {
                if (resourcePotion.getName().equals(potion)) {
                    resourcePotion.use();
                    resourcePotionsList.remove(resourcePotion);
                    break;
                }
            }

            context.json(Map.of());
        });

        app.post("/enemyAction", context -> {
            int damage = Combat.enemyAttack(enemy);
            context.json(Map.of("damage", damage));
        });

        app.post("/incrementKills", context -> {
            player.incrementKills(enemy);
            enemiesKilled++;
            if (enemiesKilled == 4) {
                enemiesKilled = 0;
                if (level != 3) {
                    // todo endless?
                    level++;
                }
            }
            context.json(Map.of(
                    "level", level,
                    "kills", enemiesKilled));
        });

        // if (Desktop.isDesktopSupported()) {
        //     Desktop.getDesktop().browse(new URI("http://localhost:8080"));
        // }
    }

    public static Map<String, String> enemyInfo() {
        return Map.of(
                "enemyName", enemy.getName(),
                "enemyImg", Images.enemies[level - 1],
                "enemyHealth", String.valueOf(enemy.getHp()),
                "enemyMaxHealth", String.valueOf(enemy.getMaxHp())
        );
    }

    public static Map<String, String> playerInfo() {
        return Map.of(
                "playerName", player.getName(),
                "playerImg", player.getImage(),
                "playerHealth", String.valueOf(player.getHealthPoints()),
                "playerMaxHealth", String.valueOf(player.getMaxHealth()),
                "playerResource", String.valueOf(player.getResourcePoints()),
                "playerMaxResource", String.valueOf(player.getMaxResourcePoints()),
                "playerOffensive", player.getFireball().getName(),
                "playerIsAlive", String.valueOf(player.isAlive())
        );
    }

    public static Map<String, Map<String, String>> postLoot(String lootType) {

        if (lootType.equals("equipment")) {
            Weapon weapon = ItemGenerator.createWeapon(level);
            Map<String, String> weaponInfo = Map.of(
                    "name", weapon.getName(),
                    "rarity", weapon.getRarity().name().toLowerCase(),
                    "minDamage", String.valueOf(weapon.getMinDamage()),
                    "maxDamage", String.valueOf(weapon.getMaxDamage()));

            Armor armor = ItemGenerator.createArmor(level);
            Map<String, String> armorInfo = Map.of(
                    "name", armor.getName(),
                    "rarity", armor.getRarity().name().toLowerCase(),
                    "healthIncrease", String.valueOf(armor.getHealthIncrease()),
                    "resourceIncrease", String.valueOf(armor.getResourceIncrease()));
            return Map.of(
                    "weapon", weaponInfo,
                    "armor", armorInfo);
        } else {
            HealthPotion.HealthPotionType healthPotionType;
            ResourcePotion.ResourcePotionType resourcePotionType;
            switch (level) {
                case 2 -> {
                    healthPotionType = standardHealthPotion;
                    resourcePotionType = standardResourcePotion;
                }
                case 3 -> {
                    healthPotionType = greaterHealthPotion;
                    resourcePotionType = greaterResourcePotion;
                }
                default -> {
                    healthPotionType = lesserHealthPotion;
                    resourcePotionType = lesserResourcePotion;
                }
            }

            HealthPotion healthPotion = new HealthPotion(healthPotionType);
            ResourcePotion resourcePotion = new ResourcePotion(resourcePotionType);

            Map<String, String> healthPotionInfo = Map.of(
                    "name", healthPotion.getName(),
                    "restoreAmount", String.valueOf(healthPotion.getRestoreAmount()));
            Map<String, String> resourcePotionInfo = Map.of(
                    "name", resourcePotion.getName(),
                    "restoreAmount", String.valueOf(resourcePotion.getRestoreAmount()));
            return Map.of(
                    "healthPotion", healthPotionInfo,
                    "resourcePotion", resourcePotionInfo);

        }
    }

    public static Mage getPlayer() {
        return player;
    }

}
