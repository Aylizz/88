import java.util.Random;

public class Druid extends Hero {
    private boolean hasSummoned = false;

    public Druid(int health, int damage, String superAbilityType) {
        super(health, damage, superAbilityType);
    }

    @Override
    public void applySuperAbility(Boss boss, Hero[] heroes) {
        if (!hasSummoned) {
            Random rand = new Random();
            boolean summonAngel = rand.nextBoolean();

            if (summonAngel) {
                System.out.println("Druid призвал Ангела! Медик усилен.");
                for (Hero hero : heroes) {
                    if (hero instanceof Medic) {
                        ((Medic) hero).boostHealing(20);
                    }
                }
            } else {
                if (boss.getHealth() < 500) {
                    int extraDamage = (int) (boss.getDamage() * 0.5);
                    boss.setDamage(boss.getDamage() + extraDamage);
                    System.out.println("Druid призвал Ворона! Урон босса увеличен на 50%.");
                } else {
                    System.out.println("Druid пытался призвать Ворона, но у босса слишком много HP.");
                }
            }
            hasSummoned = true;
        }
    }
}

