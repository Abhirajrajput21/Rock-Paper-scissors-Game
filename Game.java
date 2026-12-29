import java.util.Random;
import java.util.Scanner;

import javax.print.DocFlavor.STRING;

public class start {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("input 0 =ROCK;\ninput 1 =PAPER;\ninput 2 =SCISSORS;" );
        int humaninput =sc.nextInt();
            if (humaninput <=2) {
                System.out.println("game start , wait for opponent");
            }
            else{
                System.out.println("Enter number from 0 to 2");
            }

        Random random = new Random();
        int computerinput = random.nextInt(3);
        System.out.println("COMPUTER VALUE :" + computerinput);
        if (humaninput == 0 && computerinput == 2) {
            System.out.println(" HUMAN WON ");
        }
        else if (humaninput == 0 && computerinput ==0) {
            System.out.println("MATCH TIE , TRY AGAIN ");
        }
        else if (humaninput == 0&& computerinput ==1) {
            System.out.println(" COMPUTER WON ");
        }
        else if (humaninput == 1&& computerinput ==0) {
            System.out.println(" HUMAN WON ");
        }
        else if (humaninput == 1&& computerinput ==2) {
            System.out.println(" COMPUTER WON ");
        }
        else if (humaninput == 1&& computerinput ==1) {
            System.out.println(" MATCH TIE , TRY AGAIN ");
        }
        else if (humaninput == 2&& computerinput ==0) {
            System.out.println(" COMPUTER WON ");
        }
        else if (humaninput == 2&& computerinput ==1) {
            System.out.println(" HUMAN WON ");
        }
        else if (humaninput == 2&& computerinput ==2) {
            System.out.println(" MATCH TIE , TRY AGAIN ");
        }
        else{
            System.out.println("what are you doing , select no. from 0 to 2");
    }


}
}

















