package enemy;

import java.util.random.RandomGenerator;

/**
 * Generates random boss names using predefined names,
 * prefixes and suffixes.
 */
public record BossNameGenerator() {

    private static final String[] prefixes = {"King ", "Queen ", "Prince ", "Princess ", "Old ", "Smelly ", "Stupid ",
                                              "Lord ", "Warlord ", "Shady "
    };

    private static final String[] suffixes = {" the Destroyer", ", Eater of Worlds", " the Withered", " the Lost",
                                              " the Invincible", " of Darkness", " the Banished", " the Betrayed",
                                              " the Friendless", " of Doom", " the Ugly", " the Beautiful",
                                              " the Blind", ", Slayer of Adventurers", " the Dreadful", " the Ruthless",
                                              ", Eater of Halflings", " the Stupid", " the Cripple", " the Weak",
                                              ", Servant of Satan", " the Bloodthirsty", " the Ancient One", " the Stinky",
                                              ", Slayer of Noobs", ", Slayer of Gods"};

    private static final String[] names = {"Joel", "Martin", "Johan", "Ilias",
                                           "Båt", "David", "Stefan", "Sammie",
                                           "Pöta", "Emma", "Poornima", "Arisa",
                                           "Brian", "Hampus", "Nahid"};

    /**
     * Generates a random boss name by combining a name
     * with a prefix, a suffix, or both.
     * @return the randomly generated boss name
     */
    public static String generate() {
        StringBuilder nameBuilder = new StringBuilder();
        int random = RandomGenerator.getDefault().nextInt(0, names.length);
        String name = names[random];

        random = RandomGenerator.getDefault().nextInt(0, 21);
        if ((random >= 0) && (random < 10)) {
            // gets suffix
            random = RandomGenerator.getDefault().nextInt(0, suffixes.length);
            nameBuilder.append(name).append(suffixes[random]);
        } else if (random >= 10 && random < 20) {
            // gets prefix
            random = RandomGenerator.getDefault().nextInt(0, prefixes.length);
            nameBuilder.append(prefixes[random]).append(name);
        } else if (random == 20) {
            // gets both
            int randomPrefix = RandomGenerator.getDefault().nextInt(0, prefixes.length);
            int randomSuffix = RandomGenerator.getDefault().nextInt(0, suffixes.length);
            nameBuilder.append(prefixes[randomPrefix]).append(name).append(suffixes[randomSuffix]);
        }

        return nameBuilder.toString();
    }

}
