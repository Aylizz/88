import java.util.Random;

public class TrickyBastard extends Hero {
    private int fakeDeathRound = -1;
    private boolean isFakingDead = false;

    public TrickyBastard(int health, int damage, String superAbilityType) {
        super(health, damage, superAbilityType);
        Random rand = new Random();
        fakeDeathRound = rand.nextInt(5) + 1;
    }

    @Override
    public void applySuperAbility(Boss boss, Hero[] heroes) {
        GameContext context = GameContext.getInstance();
        int currentRound = context.getRound();

        if (currentRound == fakeDeathRound) {
            isFakingDead = true;
            System.out.println("TrickyBastard притворился мертвым!");
        } else if (currentRound == fakeDeathRound + 1) {
            isFakingDead = false;
            System.out.println("TrickyBastard вернулся в бой!");
        }

        if (!isFakingDead) {
            boss.setHealth(boss.getHealth() - this.getDamage());
            System.out.println("TrickyBastard атакует босса на " + this.getDamage());
        }
    }

    public void takeDamageFromBoss(int damage) {
        if (!isFakingDead) {
            this.setHealth(this.getHealth() - damage);
        }
    }

    public boolean isFakingDead() {
        return isFakingDead;
    }
}

