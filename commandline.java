
public class commandline {
    public static void main(String[] args) {
        if(args.length<1){
            System.out.println("Usage: java CommandLineExample <num> [length]");
        }
        try {
            int num = Integer.parseInt(args[0]);
            int len;
            if(args.length>=2){
                len = Integer.parseInt(args[1]);
            }
            else len = num;

            System.out.println("number: "+num);
            System.out.println("length: "+len);
            for(int i=0;i<len;i++){
                System.out.print(i+" ");
            }
        } catch (NumberFormatException e) {
            System.out.println("enter valid integer!");
        }
    }
}
