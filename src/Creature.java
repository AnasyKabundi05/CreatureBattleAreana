public abstract class Creature {
    protected String name;
    private int health;
    private int attackPower;
    private int maxHealth;

    public Creature(){
        this.name = "";
        this.health = 0;
        this.attackPower = 0;
        this.maxHealth = 0;
    }
    public Creature(String name, int health, int attackPower, int maxHealth){
        this.name = name;
        this.health = health;
        this.attackPower = attackPower;
        this.maxHealth = maxHealth;
    }

   public void attack(Creature target){
        //health -= attackPower;

       target.takeDamage(this.attackPower);

       //System.out.println("Grog the Goblin attacks, dealing 5 damage");
   }

   protected void takeDamage(int dmg){
        //int damage=0;

        health -= dmg;
       System.out.println("He takes great damage");
   }

   public boolean isAlive(){
        if(health > 0){
            return true;
        }
        return false;
   }

   public void display(){
       System.out.println(this);
   }

    @Override
    public String toString()
    {
        return "Name: " + name + "Health: " + health + "/" + maxHealth + "Attack: " + attackPower;
    }

}
