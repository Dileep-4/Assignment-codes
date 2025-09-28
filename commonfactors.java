import java.util.*;
public class commonfactors {
    private static void common(int[]arr){
        int mini = arr[0];
        for(int num:arr){
            if(num<mini) mini = num;
        }
        //for common factors

        boolean flag = false;
        for(int i=1;i<=mini;i++){
            boolean same = false;
            for(int num:arr){
                if(num%i!=0){
                    same = true;
                    break;
                }
            }
            if(!same){
                System.out.print(i+" ");
                flag = true;
            }
        }
        if(!flag){
            System.out.println("not found!");
        }
    }
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        if(n<=1) System.out.println("Invalid!");
        int[]arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = in.nextInt();
        }
        common(arr);

        in.close();
    }
}
