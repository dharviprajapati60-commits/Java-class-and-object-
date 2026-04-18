import java.util.Scanner;
public class Electricitybill {
    String customername;
    int units;

    Electricitybill(String customername, int units){
        this.customername=customername;
        this.units=units;
    }
    double calculatebill(){
         double bill = units * 2;  
        return bill;
    }
    double applyTax(){
        double bill=calculatebill();
        double tax=bill*0.10;
        return bill+tax;
    }
    void displaybill(){
        System.out.println("enter Name="+customername);
        System.out.println("enter untis="+units);
        System.out.println("total bill(apply tax)="+applyTax());
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter units=");
        int units=sc.nextInt();
        sc.nextLine();

        System.out.println("enter customer name=");
        String customername=sc.nextLine();

        Electricitybill e=new Electricitybill(customername, units);

        System.out.println("\n------- electricity bill details-----");
        e.displaybill();
        e.calculatebill();
        
    }
    
}
