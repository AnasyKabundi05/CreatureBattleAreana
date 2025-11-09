import java.util.Random;

public class Dragon extends Creature{
    private int fireBreathPower;

    public Dragon(String name, int health, int attackPower, int maxHealth, int fireBreathPower) {
        super(name, health, attackPower, maxHealth);
        this.fireBreathPower = fireBreathPower;
    }

    @Override
    public void attack(Creature target) {

        if (new Random().nextBoolean())
        {
            breatheFire(target);
        }
        else
        {
            super.attack(target);
        }

    }

    public void breatheFire(Creature target){
        target.takeDamage(fireBreathPower);
        System.out.println("Fire balls have been fired");
    }

}
