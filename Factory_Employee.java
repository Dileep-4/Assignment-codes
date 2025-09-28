public class Factory_Employee extends Employee{
    private int bus_no;
    private boolean emp_boards;
    public Factory_Employee(int id, String name, int bus_no, boolean emp_boards){
        super(id,name);
        this.bus_no = bus_no;
        this.emp_boards = emp_boards;
    }
    public int getbusno(){
        return bus_no;
    }
    public boolean empboards(){
        return emp_boards;
    }
    @Override
    public void display(){
        super.display();
        System.out.println("Bus number: "+bus_no);
        System.out.println("boards bus: "+(emp_boards?"Yes":"no"));
    }
    public static void main(String[] args) {
        Factory_Employee emp1 = new Factory_Employee(1001, "Dileep", 01, true);
        emp1.display();
    }
}
