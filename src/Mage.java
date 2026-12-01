import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class Mage extends Hero {
    public Mage(String name, double hp, int stamina, double armor, double damage, boolean isGamerPlay) {
        super(name, hp, stamina, armor, damage, isGamerPlay);
    }

    @Override
    public boolean isCellVisible(Position position) {
        return Math.abs(this.getPosition().getX() - position.getX()) <= 5
                && Math.abs(this.getPosition().getY() - position.getY()) <= 5;
    }

    @Override
    public void ability(Hero hero) {
        double fireball = getDamage() * 2;
        if (hero.getArmorLevel() - getDamage() > 0) {
            hero.setHpLevel(hero.getHpLevel() - getDamage());
        } else {
            hero.setHpLevel(hero.getHpLevel() - fireball);
        }
        setStaminaLevel(getStaminaLevel() - 3);
    }

    @Override
    public void passive() {
        setArmor(getArmorLevel() + 5 * getPassiveStamina());
        setStaminaLevel(getStaminaLevel() - getPassiveStamina());
    }

    @Override
    public String getIcon() {
        return "M";
    }
}
