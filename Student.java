public class Student {
    private int admin_no;
    private String Student_name;
    private String course_joined;
    private double fee;

    private static final double java_fee = 10000;
    private static final double python_fee = 7500;

    // public Student(int admin_no, String Student_name){
    //     this.admin_no = admin_no;
    //     this.Student_name = Student_name;
    //     this.course_joined = "JAVA";
    //     this.fee = 0;
    // }
    public Student(int admin_no, String Student_name, String course){
        this.admin_no = admin_no;
        this.Student_name = Student_name;
        this.course_joined = course.toUpperCase();
        this.fee = 0;
    }

    public double getTotalfee(){
        if(course_joined.equals("JAVA")){
            return java_fee;
        }
        else return python_fee;
    }

    public double fee_paid(){
        return fee;
    }

    public double getdue(){
        return getTotalfee()-fee_paid();
    }

    public void payment(double amount){
        if(amount<=0){
            System.out.println("not able to do a payment!");
            return;
        }
        double due = getdue();
        if(due<=0){
            System.out.println("No dues!");
        }
        else if(amount>due){
            System.out.println("thanks for paying fee! take your remaining amount"+ Math.abs(amount-due));
        }
        else{
            fee += amount;
            System.out.println(amount +" received. due is: "+getdue());
        }
    }

    public void display(){
        System.out.println("Admin no.: "+admin_no);
        System.out.println("Student name: "+Student_name);
        System.out.println("Course joined: "+course_joined);
        System.out.println("Fee Paid: "+fee);
        System.out.println("Total fee: "+getTotalfee());
        System.out.println("Due amount: "+getdue());
    }

    public static void main(String[] args) {
        Student s1 = new Student(9870,"Dileep","JAVA");
        Student s2 = new Student(9873,"jathin","JAVA");
        Student s3 = new Student(9876,"Sasidhar","PYTHON");
        Student s4 = new Student(9879,"Venkat Sai","PYTHON");
        Student s5 = new Student(9882,"Ugandhar","JAVA");

        s1.payment(4000);
        s1.payment(6000);
        System.out.println("student-1 info: ");
        s1.display();

        s2.payment(10000);
        System.out.println("student-2 info: ");
        s2.display();

        s3.payment(7500);
        System.out.println("student-3 info: ");
        s3.display();

        s4.payment(4500);
        s4.payment(3000);
        System.out.println("student-4 info: ");
        s4.display();

        s5.payment(10000);
        System.out.println("student-5 info: ");
        s5.display();
    }
}
