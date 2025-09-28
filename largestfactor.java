import java.util.*;
public class largestfactor {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        if(n<=1) System.out.println("Invalid !");
        else{
            for(int i=n/2;i>0;i--){
                if(n%i==0) System.out.println(i);
                else System.out.println(1);
            }
        }
        in.close();
    }
}
