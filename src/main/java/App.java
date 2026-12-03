import enemy.Enemy;
import enemy.EnemyGenerator;
import io.javalin.Javalin;
import player.Mage;
import player.PlayerClass;
import player.Warrior;
import player.consumables.HealthPotion;
import player.consumables.ResourcePotion;
import player.equipment.Armor;
import player.equipment.ItemGenerator;
import player.equipment.Weapon;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class App {

    private static Javalin app;
    private static PlayerClass player;
    private static Enemy enemy;
    private static int level = 1;
    private static int enemiesKilled = 0;

    @SuppressWarnings("unchecked")
    public static void main() {

        app = Javalin.create(config -> {
            config.staticFiles.add("/public");
        }).start(1337);

        app.post("/newEnemy", context -> {
            enemy = EnemyGenerator.create(level, enemiesKilled);
            context.json(enemyInfo());
        });

        app.post("/createCharacter",context -> {
           Map<String, String> body = context.bodyAsClass(Map.class);
           String name = body.get("name");
           String playerClass = body.get("class");

           switch (playerClass) {
               case "mage" -> {
                   player = new Mage(name);
               }
               case "warrior" -> {
                   player = new Warrior(name);
               }
           }

        });

        app.post("/loot", context -> {
            context.json(postLoot());
        });

        app.post("/chosenLoot", context -> {
            String result = context.body();
            switch (result) {
                case "weapon" -> {
                    Weapon weapon = ItemGenerator.createWeapon(level, player);
                    player.setWeapon(weapon);
                    context.json(Map.of(
                            "name", weapon.getName(),
                            "rarity", weapon.getRarity().name().toLowerCase(),
                            "minDamage", String.valueOf(weapon.getMinDamage()),
                            "maxDamage", String.valueOf(weapon.getMaxDamage())
                    ));
                }
                case "armor" -> {
                    Armor armor = ItemGenerator.createArmor(level, player);
                    player.setArmor(armor);
                    context.json(Map.of(
                            "name", armor.getName(),
                            "rarity", armor.getRarity().name().toLowerCase(),
                            "healthIncrease", String.valueOf(armor.getHealthIncrease())
                    ));
                }
                case "healthPotion" -> {
                    HealthPotion healthPotion;
                    switch (level) {
                        case 1 -> {
                            healthPotion = new HealthPotion(HealthPotion.HealthPotionType.LESSER, player);
                        }
                        case 2 -> {
                            healthPotion = new HealthPotion(HealthPotion.HealthPotionType.STANDARD, player);
                        }
                        case 3 -> {
                            healthPotion = new HealthPotion(HealthPotion.HealthPotionType.GREATER, player);
                        }
                        default -> {
                            healthPotion = new HealthPotion(HealthPotion.HealthPotionType.MAJOR, player);
                        }
                    }
                    player.addHealthPotion(healthPotion);
                    context.json(Map.of());
                }
                case "resourcePotion" -> {
                    ResourcePotion resourcePotion;
                    switch (level) {
                        case 1 -> {
                            resourcePotion = new ResourcePotion(ResourcePotion.ResourcePotionType.LESSER, player);
                        }
                        case 2 -> {
                            resourcePotion = new ResourcePotion(ResourcePotion.ResourcePotionType.STANDARD, player);
                        }
                        case 3 -> {
                            resourcePotion = new ResourcePotion(ResourcePotion.ResourcePotionType.GREATER, player);
                        }
                        default -> {
                            resourcePotion = new ResourcePotion(ResourcePotion.ResourcePotionType.MAJOR, player);
                        }
                    }
                    player.addResourcePotion(resourcePotion);
                    context.json(Map.of());
                }
            }
        });

        app.post("/player", context -> {
            context.json(playerInfo());
        });

        app.post("/background", context -> {
            String imgPath = Images.backgrounds[level];
            context.json(Map.of("bgImg", imgPath));
        });

        app.post("/update", context -> {
            if (enemy != null) {
                context.json(postUpdate());
            }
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
               "resourceIncrease", String.valueOf(armor.getResourceIncrease())
            ));
        });

        app.post("/updatePlayerWeapon", context -> {
            Weapon weapon = player.getWeapon();
            context.json(Map.of(
                "name", weapon.getName(),
                "rarity", weapon.getRarity().name().toLowerCase(),
                "minDamage", String.valueOf(weapon.getMinDamage()),
                "maxDamage", String.valueOf(weapon.getMaxDamage()),
                "resourceIncrease", String.valueOf(weapon.getResourceIncrease())
            ));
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
                    "resourcePotions", resourcePotionMap
            ));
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
                    "kills", String.valueOf(enemiesKilled)
                    )
            );
        });

        app.post("/playerAction", context -> {
            Map<String, String> body = context.bodyAsClass(Map.class);
            String result = body.get("action");
            switch (result) {
                case "offensive" -> {
                    int damage = Combat.playerAttack(enemy, player.getOffensiveAbility());
                    context.json(Map.of("damage", damage,
                                        "spell", player.getOffensiveAbility().getName(),
                                        "image", player.getOffensiveCastImage()));
                }
                case "defensive" -> {
                    player.getDefensiveAbility().cast();
                }
                case "forfeit" -> {

                }
            }
        });

        app.post("/usePotion", context -> {
            String potion = context.body();

            List<HealthPotion> healthPotionsList = player.getHealthPotions();
            for (HealthPotion healthPotion : healthPotionsList) {
                if (healthPotion.getName().equals(potion)) {
                    healthPotion.use();
                    // int index = healthPotionsList.indexOf(healthPotion);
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
            int damage = Combat.enemyAttack(enemy, player);
            context.json(Map.of("damage", damage));
        });

        app.post("/incrementKills", context -> {
            player.incrementKills(enemy);
            enemiesKilled++;
            if (enemiesKilled == 4) {
                level++;
                enemiesKilled = 0;
            }
            context.json(Map.of(
                "level", String.valueOf(level),
                "kills", String.valueOf(enemiesKilled)
            ));
        });

//        if (Desktop.isDesktopSupported()) {
//            Desktop.getDesktop().browse(new URI("http://localhost:8080"));
//        }
    }

    public static Map<String, String> enemyInfo() {

        HashMap<String, String> map = new HashMap<>();
        map.put("enemyName", enemy.getName());
        map.put("enemyImg", Images.enemies[level - 1]);
        map.put("enemyHealth", String.valueOf(enemy.getHp()));
        map.put("enemyMaxHealth", String.valueOf(enemy.getMaxHp()));

        return map;
    }

    public static Map<String, String> playerInfo() {
        HashMap<String, String> map = new HashMap<>();
        map.put("playerName", player.getName());
        map.put("playerImg", player.getImage());
        map.put("playerHealth", String.valueOf(player.getHealthPoints()));
        map.put("playerMaxHealth", String.valueOf(player.getMaxHealth()));
        map.put("playerResource", String.valueOf(player.getResourcePoints()));
        map.put("playerMaxResource", String.valueOf(player.getMaxResourcePoints()));
        map.put("playerOffensive", player.getOffensiveAbility().getName());
        map.put("playerDefensive", player.getDefensiveAbility().getName());
        map.put("playerIsAlive", String.valueOf(player.isAlive()));

        return map;
    }

    public static Map<String, String> postUpdate() {

        HashMap<String, String> map = new HashMap<>();
        map.put("level", String.valueOf(level));
        map.put("killed", String.valueOf(enemiesKilled));

        map.put("playerHealth", String.valueOf(player.getHealthPoints()));
        map.put("playerMaxHealth", String.valueOf(player.getMaxHealth()));
        map.put("playerResource", String.valueOf(player.getResourcePoints()));
        map.put("playerMaxResource", String.valueOf(player.getMaxResourcePoints()));

        map.put("playerArmorName", player.getArmor().getName());
        map.put("armorRarity", player.getArmor().getRarity().name().toLowerCase());
        map.put("playerWeaponName", player.getWeapon().getName());
        map.put("weaponRarity", player.getWeapon().getRarity().name().toLowerCase());

        map.put("enemyHealth", String.valueOf(enemy.getHp()));
        map.put("enemyMaxHealth", String.valueOf(enemy.getMaxHp()));
        map.put("enemyIsAlive", String.valueOf(enemy.isAlive()));

        return map;
    }

    public static Map<String, Map<String, String>> postLoot() {

        if (enemiesKilled < 3) {
            HealthPotion.HealthPotionType healthPotionType;
            ResourcePotion.ResourcePotionType resourcePotionType;
            switch (level) {
                case 1 -> {
                    healthPotionType = HealthPotion.HealthPotionType.LESSER;
                    resourcePotionType = ResourcePotion.ResourcePotionType.LESSER;
                }
                case 2 -> {
                    healthPotionType = HealthPotion.HealthPotionType.STANDARD;
                    resourcePotionType = ResourcePotion.ResourcePotionType.STANDARD;
                }
                case 3 -> {
                    healthPotionType = HealthPotion.HealthPotionType.GREATER;
                    resourcePotionType = ResourcePotion.ResourcePotionType.GREATER;
                }
                default -> {
                    healthPotionType = HealthPotion.HealthPotionType.MAJOR;
                    resourcePotionType = ResourcePotion.ResourcePotionType.MAJOR;
                }
            }

            HealthPotion healthPotion = new HealthPotion(healthPotionType);
            ResourcePotion resourcePotion = new ResourcePotion(resourcePotionType);

            Map<String, String> healthPotionInfo = Map.of(
                    "name", healthPotion.getName(),
                    "restoreAmount", String.valueOf(healthPotion.getRestoreAmount())
            );
            Map<String, String> resourcePotionInfo = Map.of(
                    "name", resourcePotion.getName(),
                    "restoreAmount", String.valueOf(resourcePotion.getRestoreAmount())
            );
            return Map.of("healthPotion", healthPotionInfo, "resourcePotion", resourcePotionInfo);

        } else {
            Weapon weapon = ItemGenerator.createWeapon(level, player);
            Map<String, String> weaponInfo = Map.of(
                    "name", weapon.getName(),
                    "rarity", weapon.getRarity().name().toLowerCase(),
                    "minDamage", String.valueOf(weapon.getMinDamage()),
                    "maxDamage", String.valueOf(weapon.getMaxDamage()),
                    "resourceIncrease", String.valueOf(weapon.getResourceIncrease())
            );

            Armor armor = ItemGenerator.createArmor(level, player);
            Map<String, String> armorInfo = Map.of(
                    "name", armor.getName(),
                    "rarity", armor.getRarity().name().toLowerCase(),
                    "type", armor.getArmorType().name().toLowerCase(),
                    "healthIncrease", String.valueOf(armor.getHealthIncrease())
            );
            return Map.of("weapon", weaponInfo, "armor", armorInfo);
        }

    }


}
