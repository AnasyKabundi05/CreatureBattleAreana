//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

    Dragon c1 = new Dragon("Gribble the Sneaky", 70, 25, 70,30);
    Goblin c2 = new Goblin("Grog the Goblin", 50, 15, 50,15);

    BattleAreana.fight(c1,c2);
    }
}