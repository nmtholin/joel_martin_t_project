package player.equipment;

import player.PlayerClass;
import player.equipment.mage_armor.ArchmageRobe;
import player.equipment.mage_armor.MageArmor;
import player.equipment.mage_armor.Robe;
import player.equipment.mage_weapons.InfernoWand;
import player.equipment.mage_weapons.OakStaff;
import player.equipment.mage_weapons.SirenWand;
import player.equipment.warrior_armor.CrusaderArmor;
import player.equipment.warrior_armor.ElvenMail;
import player.equipment.warrior_armor.PlateArmor;
import player.equipment.warrior_weapons.Broadsword;
import player.equipment.warrior_weapons.ExecutionersAxe;
import player.equipment.warrior_weapons.Zweihander;

public class ItemGenerator {


   public static Weapon createWeapon(int level, PlayerClass player) {
        switch (level) {
            case 1 ->  {
                if (player.getClassType().name().equals("MAGE")) {
                    return new OakStaff();
                } else return new Broadsword();
            }
            case 2 -> {
                if (player.getClassType().name().equals("MAGE")) {
                   return new SirenWand();
                } else return new ExecutionersAxe();
            }
            case 3 -> {
                if (player.getClassType().name().equals("MAGE")) {
                    return new InfernoWand();
                } else return new Zweihander();
            }
        }
        return null;
   }

   public static Armor createArmor(int level, PlayerClass player) {
       switch (level) {
          case 1 -> {
              if (player.getClassType().name().equals("MAGE")) {
                  return new Robe();
              } else return new PlateArmor();
          }
          case 2 -> {
              if (player.getClassType().name().equals("MAGE")) {
                  return new MageArmor();
              } else return new ElvenMail();
          }
          case 3 -> {
              if (player.getClassType().name().equals("MAGE")) {
                  return new ArchmageRobe();
              } else return new CrusaderArmor();
          }
       }
       return null;
   }

}
