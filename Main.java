import java.util.Random;
import java.util.Scanner;
import java.util.Random.*;
class guessingGame{
    int scretNo;
    int attempt;

//constructor
    guessingGame() {
        Random ran = new Random();
        scretNo = ran.nextInt(100)+1;
        attempt=0;
    }

    void startGame(){
        int Main; 
        System.out.println("=====================");
        System.out.println("     GAME START     ");
        System.out.println("===========================");

        do{
            Scanner sc = new Scanner(System.in);
            Main = sc.nextInt();
            
            if(Main>scretNo){
                System.out.println("TOO HIGH");
            }
                
            else if(Main<scretNo){
                System.out.println("TOO LoW");
            }
            else{
                System.out.println("CONGRATULATION YOU WON !");
                System.out.println("NO OF ATTEMPT: ="+attempt);
                System.out.println("THE SERET NO WAS="+scretNo);
            }
        }while(Main != scretNo);
        System.out.println("=====================");
        System.out.println("         GAME OVER       ");
        System.out.println("===========================");
    }
}
public class Main{
    public static void main(String args []) {
        guessingGame game = new guessingGame();
        game.startGame ();

            }
        }
