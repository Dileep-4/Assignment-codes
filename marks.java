import java.util.*;
public class marks {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String s = in.nextLine();
        String[]arr = s.split(",");
        int total =0;
        for(int i=0;i<arr.length;i++){
            total += Integer.parseInt(arr[i]);
        }
        System.out.println(total);
    }
}
