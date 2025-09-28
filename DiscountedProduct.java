public class DiscountedProduct extends Product17{
    private double discount;
    public DiscountedProduct(String name, double Price, double discount){
        super(name,Price);
        this.discount = discount;
    }
    @Override
    public double getNetPrice(){
        return Price-(Price*discount/100);
    }
    @Override
    public void print(){
        super.print();
        System.out.println("Discount: " + discount + "%");
        System.out.println("Net Price: " + getNetPrice());
    }
    public static void main(String[] args) {
        DiscountedProduct p2 = new DiscountedProduct("violin", 86000, 20);
        System.out.println("Discount on product: ");
        p2.print();
    }
}
