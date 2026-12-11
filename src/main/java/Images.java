/**
 * Collected images for enemies (normal and bosses) and backgrounds
 */
public class Images {

    private final static String imp = "images/enemies/imp.png";
    private final static String minotaur = "images/enemies/minotaur.png";
    private final static String skeleton = "images/enemies/skeleton.png";
    public static String[] normalEnemies = {imp, skeleton, minotaur};

    private final static String impBoss = "images/enemies/demon.png";
    private final static String skeletonBoss = "images/enemies/skeletor.png";
    private final static String minotaurBoss = "images/enemies/taurus.png";
    public static String[] bosses = {impBoss, skeletonBoss, minotaurBoss};

    public static String windows = "images/backgrounds/windows.jpg";
    public static String cowField = "images/backgrounds/cow_field.jpg";
    public static String catacombs = "images/backgrounds/catacombs.jpg";
    public static String hell = "images/backgrounds/hell.jpg";
    public static String[] backgrounds = {windows, hell, catacombs, cowField};

}
