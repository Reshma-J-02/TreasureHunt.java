import java.util.Scanner;
public class TreasureHuntAdventure
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int health=100;
        int coins=0;
        boolean gameover=false;
        System.out.println("===Treasure Hunt Adventure===");
        System.out.println("you start with 100 health and 0 coins.\n");
        while(!gameover)
        {
            System.out.println("choose an action:");
            System.out.println("1.Fight a monster(-20 health,+10 coins)");
            System.out.println("2.Search a treasure(-10 health,+20 coins)");
            System.out.println("3.Rest(+15 health,-5 coins)");
            System.out.println("4.Check status");
            System.out.println("5.Quit");
            System.out.println("Enter choice(1-5):");
            int choice=sc.nextInt();
            if(choice==1)
            {
                health=health-20;
                coins=coins+10;
                System.out.println("you fought a monster!Health:"+health+"Coins" +coins);
            }  if (choice==2) {
            health-=10;
            coins+=20;
            System.out.println("you treasure! Health:"+health+"Coins"+coins);
        }else if (choice==3) {
            health+=15;
            coins-=5;
            System.out.println("you rested well!Health:"+health+"Coins"+coins);
        }else if (choice==4) {
            System.out.println("Status Health:"+health+"Coins"+coins);
        }else if(choice==5){
            System.out.println("you ended your adventure with"+coins+"coins.");
            gameover=true;
        }else{
            System.out.println("Invalid choice.");
        }
            if(!gameover)
            {
                if(coins>=100){
                    System.out.println("you win your adventure!");
                    gameover=true;
                }
                else if(health<=0) {
                    System.out.println("you lost your adventure!");
                    gameover = true;
                }
            }
            System.out.println();

        }
        sc.close();
    }
}

