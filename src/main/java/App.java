import enemy.Enemy;
import enemy.EnemyGenerator;
import io.javalin.Javalin;
import player.Mage;
import player.PlayerClass;
import player.Warrior;

import java.awt.Desktop;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;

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

        player = new Mage("Martin");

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

        app.post("/player", context -> {
            context.json(postPlayer(player));
        });

        app.post("/background", context -> context.result(Images.backgrounds[level]));

        enemy = EnemyGenerator.create(level, enemiesKilled);

        app.post("/enemy", context -> {
            if (enemy != null) {
                context.json(postEnemy(enemy));
            }
        });

        app.post("/update", context -> {
            if (enemy != null) {
                context.json(postUpdate(player, enemy));
            }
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

        app.post("/enemyAction", context -> {
            int damage = Combat.enemyAttack(enemy, player);
            context.json(Map.of("damage", damage));
        });


//        if (Desktop.isDesktopSupported()) {
//            Desktop.getDesktop().browse(new URI("http://localhost:8080"));
//        }
    }

    public static Map<String, String> postEnemy(Enemy enemy) {

        HashMap<String, String> map = new HashMap<>();
        map.put("enemyName", enemy.getName());
        map.put("enemyImg", Images.enemies[level - 1]);
        map.put("enemyHealth", String.valueOf(enemy.getHp()));
        map.put("enemyMaxHealth", String.valueOf(enemy.getMaxHp()));

        return map;
    }

    public static Map<String, String> postPlayer(PlayerClass player) {
        HashMap<String, String> map = new HashMap<>();
        map.put("playerName", player.getName());
        map.put("playerImg", player.getImage());
        map.put("playerHealth", String.valueOf(player.getHealthPoints()));
        map.put("playerMaxHealth", String.valueOf(player.getMaxHealth()));
        map.put("playerResource", String.valueOf(player.getResourcePoints()));
        map.put("playerMaxResource", String.valueOf(player.getMaxResourcePoints()));
        map.put("playerOffensive", player.getOffensiveAbility().getName());
        map.put("playerDefensive", player.getDefensiveAbility().getName());

        return map;
    }

    public static Map<String, String> postUpdate(PlayerClass player, Enemy enemy) {

        HashMap<String, String> map = new HashMap<>();
        map.put("level", String.valueOf(Main.getLevel()));
        map.put("killed", String.valueOf(Main.getEnemiesKilled()));
        map.put("playerHealth", String.valueOf(player.getHealthPoints()));
        map.put("playerMaxHealth", String.valueOf(player.getMaxHealth()));
        map.put("playerResource", String.valueOf(player.getResourcePoints()));
        map.put("playerMaxResource", String.valueOf(player.getMaxResourcePoints()));
        map.put("enemyHealth", String.valueOf(enemy.getHp()));
        map.put("enemyMaxHealth", String.valueOf(enemy.getMaxHp()));

        return map;
    }


}
