
public class Counter {
    private int number;
    public Counter(){
        this.number =0;
    }
    public Counter(int val){
        this.number = val;
    }
    public void increment(){
        number+=1;
    }
    public void decrement(){
        number-=1;
    }
    public int getCount(){
        return number;
    }
    public static void main(String[] args) {
        Counter c1 = new Counter();
        Counter c2 = new Counter(25);

        c1.increment();
        c1.increment();
        c1.increment();
        c1.decrement();
        System.out.println(c1.getCount());

        c2.increment();
        c2.decrement();
        System.out.println(c2.getCount());
    }
}
