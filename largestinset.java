import java.util.*;
public class largestinset {
    private static int largest(Set<Integer>set){
        if(set==null || set.size()==0) return 0;
        return Collections.max(set);
    }
    public static void main(String[]args){
        Set<Integer> set = new HashSet<>();
        set.add(10);
        set.add(23);
        set.add(34);
        set.add(12);
        set.add(4);
        set.add(24);
        set.add(987);

        int res = largest(set);
        System.out.println(res);
    }
}
