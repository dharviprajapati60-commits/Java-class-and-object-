import java.util.Scanner;
public class Recharge {
    int mobileno;
    double planammount;

    Recharge(int mobileno, double planammount){
        this.mobileno=mobileno;
        this.planammount=planammount;
    }
    double applyoffer(){
        double disccount=planammount*0.10;
        return planammount-disccount;
    }
    double calculatefinalAmmount(){
        return applyoffer();

    }
    void displayRechargedetails(){
        System.out.println("Mobile no="+mobileno);
        System.out.println("Planammount="+planammount);
        System.out.println("apply offer(after apply)="+applyoffer());
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter mobile no=");
        int mobileno=sc.nextInt();

        System.out.println("enter planammount=");
        double planammount=sc.nextDouble();

        Recharge r=new Recharge(mobileno, planammount);

        System.out.println("\n ---Recharge details----");
        r.calculatefinalAmmount();
        r.displayRechargedetails();


    }
}
