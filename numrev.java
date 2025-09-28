import java.util.*;
public class numrev {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int rev = 0;
        while(n!=0){
            int dig = n%10;
            rev = rev*10 + dig;
            n = n/10;
        }
        System.out.println(rev);
        in.close();
    }
}
