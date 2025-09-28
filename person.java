import java.util.*;
public class person {
    private String fname;
    private String lname;

    public person(String fname, String lname){
        this.fname = fname;
        this.lname = lname;
    }

    public String getfname(){
        return fname;
    }
    public String getlname(){
        return lname;
    }

    @Override
    public boolean equals(Object o){
        if(this==o) return true;
        if(o==null || getClass() != o.getClass()) return false;
        person p = (person) o;
        return Objects.equals(fname, p.fname) && Objects.equals(lname, p.lname);
    }
    @Override
    public int hashCode(){
        return Objects.hash(fname, lname);
    }

    @Override
    public String toString(){
        return "Person{"+"firstname = "+fname+" lastname = "+lname+" }";
    }

    public static void main(String[] args) {
        person p1 = new person("Dileep", "Manyapuri");
        person p2 = new person("Jathin" ,"Reddy");
        person p3 = new person("Sasi", "BhAAi");

        System.out.println(p1.equals(p2));
        System.out.println(p1.equals(p3));

        System.out.println(p1.hashCode());
        System.out.println(p2.hashCode());
        System.out.println(p3.hashCode());

        System.out.println(p1.toString());
    }
}
