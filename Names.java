import java.util.*;

public class Names {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<String> names = new ArrayList<>();
        String name;

        System.out.println("Enter names (type 'END' to finish):");

        while (true) {
            System.out.print("Name: ");
            name = in.nextLine();

            if (name.equalsIgnoreCase("END")) {
                break; 
            }
            names.add(name); 
        }

        System.out.println("\nAll names:");
        if (names.isEmpty()) {
            System.out.println("No names were entered.");
        } else {
            String result = String.join("-", names);
            System.out.println(result);
        }

        // for(int i=0;i<names.size();i++){
        //     System.out.print(names.get(i)+"-");
        // }
    }
}
