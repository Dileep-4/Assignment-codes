public class ImportedProduct extends Product17{
    private double importduty;
    public ImportedProduct(String name, double price, double importduty){
        super(name, price);
        this.importduty = importduty;
    }
    @Override
    public double getNetPrice(){
        return Price+(Price*importduty/100);
    }
    @Override
    public void print() {
        super.print();
        System.out.println("Import Duty: " + importduty );
        System.out.println("Net Price: " + getNetPrice());
    }

    public static void main(String[] args) {
        ImportedProduct p1 = new ImportedProduct("guitar", 97000, 300);
        System.out.println("Imported Product: ");
        p1.print();
    }
}
