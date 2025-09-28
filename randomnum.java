import java.util.*;
public class randomnum {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int mini = 1, maxi = 25;
        int number = (int)(mini+(Math.random()*(maxi-mini+1)));
        // System.out.println(number);
        int attempts = 3;
        for(int i=1;i<=attempts;i++){
            int guess = in.nextInt();
            if(guess==number){
                System.out.println("guessed number is correct!");
                break;
            }
            else if(guess>number) System.out.println("guessed number is greater than actual number!");
            else System.out.println("guessed number is lesser than actual number!");
        }
    }
}
