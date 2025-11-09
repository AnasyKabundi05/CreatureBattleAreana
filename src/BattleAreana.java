public class BattleAreana {
    public static void fight(Creature c1, Creature c2){

        int round=1;
        while (c1.isAlive() && c2.isAlive()) {

            c1.attack(c2);

            if (!c2.isAlive())
            {
                break;
            }

            c2.attack(c1);

            c1.display();
            c2.display();
            round++;
        }

        System.out.println("---BATTLE OVER---");

        if(c1.isAlive()){
            System.out.println("Winner is " + c1);
        }else if (c2.isAlive())
        {
            System.out.println("Winner is " + c2);
        }
        else {
            System.out.println("draw");
        }
    }
}
