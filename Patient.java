import java.util.Scanner;
public class Patient {

    int id;
    String name;
    double charges;

    Patient(int id, String name,double charges){
        this.id=id;
        this.name=name;
        this.charges=charges;
    }
    double calculatetotalbill(){
        return charges;

    }
    void addcharges(double amount){
        charges=charges+amount;

    }
    void displaybill(){
        System.out.println("Id="+id);
        System.out.println("Name="+name);
        System.out.println("Charges="+charges);
        System.out.println("Total bill="+calculatetotalbill());
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);

        System.out.println("enter id=");
        int id=sc.nextInt();
        sc.nextLine();

        System.out.println("enter name=");
        String name=sc.nextLine();

        System.out.println("enter charges=");
        double charges=sc.nextDouble();

        Patient p=new Patient(id, name, charges);

        System.out.println("\n------ Patient details------");
        p.displaybill();
    }

}
