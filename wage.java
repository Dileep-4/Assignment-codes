import java.util.*;
public class wage {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        int day = in.nextInt();
        int hours = in.nextInt();

        int cost = switch(day){
            case 1,2,3-> 200;
            case 4,5-> 400;
            case 6->600;
            case 7->700;
            default->{
                System.out.println("Invalid!");
                yield 0;
            }
        };

        int wages = cost*hours;

        if(wages>2000){
            double bonus = wages*0.10;
            wages += bonus;
        }
        System.out.println(wages);

        in.close();
    }
}
