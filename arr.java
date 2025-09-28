import java.util.*;
public class arr {
    public static void main(String[] args) {
        int n = 10, sum=0;
        int[]array = new int[n];
        Random r = new Random();
        for(int i=0;i<n;i++){
            array[i] = r.nextInt(100);
            sum+=array[i];
            System.out.print(array[i]+" ");;
        }
        double avg = (double) sum/n ;
        System.out.println();
        System.out.println("average: "+avg);

        System.out.println("numbers greater than avg: ");
        for(int num:array){
            if(num>avg){
                System.out.print(num+" ");
            }
        }
        System.out.println();
    }
}
