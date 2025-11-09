public class Goblin extends Creature{
    private double dodgeChance;

    public Goblin(String name, int health, int attackPower, int maxHealth, double dodgeChance) {
        super(name, health, attackPower, maxHealth);
        this.dodgeChance = dodgeChance;
    }

    @Override
    public void takeDamage(int damage)
    {
        if (Math.random() < this.dodgeChance)
        {
            // Dodged
        }
        else
        {
            super.takeDamage(damage);
        }
    }



}
