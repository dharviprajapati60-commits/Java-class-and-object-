import java.util.Scanner;

public class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary){
        this.id=id;
        this.name=name;
        this.salary=salary;
        }

       void applybonus(){
        double bonus=salary*0.10;
        salary=salary+bonus;

       }
     double calculatesalary(){
        double deductions=salary*0.05;
         return salary-deductions;
       }
       void displaysalaryslip(){
        System.out.println("enter id="+id);
        System.out.println("enter name="+name);
        System.out.println("enter salary="+salary);
       }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter id=");
        int id=sc.nextInt();
        sc.nextLine();

        System.out.println("enter name=");
        String name=sc.nextLine();

        System.out.println("enter salary=");
        double salary=sc.nextDouble();

        Employee e=new Employee(id,name,salary);

        e.applybonus();

        System.out.println("\n salaryslip details");
        e.displaysalaryslip();
    }
    
}
