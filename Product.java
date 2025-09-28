public class Product {
    private int prod_id;
    private String prod_name;
    private double price;
    private int quantity_on_hand;

    public Product(int prod_id, String prod_name, double price){
        this.prod_id = prod_id;
        this.prod_name = prod_name;
        this.price = price;
    }

    public double getNetPrice(){
        return price*1.12;
    }
    public void purchase(int quant){
        if(quant>0){
            quantity_on_hand = quant;
            System.out.println(quant+" units purchased "+quantity_on_hand);
        }
        else{
            System.out.println("Invalid!");
        }
    }

    public void sell(int quant){
        if(quant>0 && quant<=quantity_on_hand){
            quantity_on_hand -= quant;
            System.out.println(quant+" units sold. remaining quantity: "+quantity_on_hand);
        }
        else{
            System.out.println("selling not possible!");
        }
    }

    public void display() {
        System.out.println("Product ID: " + prod_id);
        System.out.println("Product Name: " + prod_name);
        System.out.println("Base Price: " + price);
        System.out.println("Net Price (with tax): " + getNetPrice());
        System.out.println("Quantity on Hand: " + quantity_on_hand);
    }

    public static void main(String[] args) {
        Product p1 = new Product(101, "HP-Laptop", 51500.0);
        p1.display();
        p1.purchase(20);
        p1.sell(8);
        p1.sell(17);
        p1.display();
    }
}
