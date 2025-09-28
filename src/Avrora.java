public class Avrora extends Hero {
    private boolean hasDisappeared = false;
    private int invisibleRounds = 0;
    private int accumulatedDamage = 0;

    public Avrora(int health, int damage, String superAbilityType) {
        super(health, damage, superAbilityType);
    }

    @Override
    public void applySuperAbility(Boss boss, Hero[] heroes) {
        if (!hasDisappeared) {
            invisibleRounds = 2;
            hasDisappeared = true;
            System.out.println("Avrora вошла в режим невидимости на 2 раунда!");
        } else if (invisibleRounds > 0) {
            invisibleRounds--;
            System.out.println("Avrora невидима и копит урон...");
        } else if (accumulatedDamage > 0) {
            boss.setHealth(boss.getHealth() - accumulatedDamage);
            System.out.println("Avrora вернула накопленный урон боссу: " + accumulatedDamage);
            accumulatedDamage = 0;
        }
    }

    public void takeDamageFromBoss(int damage) {
        if (invisibleRounds > 0) {
            accumulatedDamage += damage;
        } else {
            this.setHealth(this.getHealth() - damage);
        }
    }
}

