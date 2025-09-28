public class Product17 {
    protected String name;
    protected double Price;

    public Product17(String name, double Price) {
        this.name = name;
        this.Price = Price;
    }

    public void setPrice(double price) {
        this.Price = price;
    }

    public double getNetPrice() {
        return Price;
    }

    public void print() {
        System.out.println("Product Name: " + name);
        System.out.println("Base Price: " + Price);
    }

}
