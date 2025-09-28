import java.util.*;
public class fivenums {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        int sum = 0;
        for(int i=1;i<=5;i++){
            int n= in.nextInt();
            sum+=n;
        }
        double avg = (double) sum/5;
        System.out.println("average of 5 numbers is: "+avg);

        in.close();
    }
}
