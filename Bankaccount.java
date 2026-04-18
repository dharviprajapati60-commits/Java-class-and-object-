import java.util.Scanner;
public class Bankaccount {
        int accno;
        String name;
        double balance;

        Bankaccount(int accno, String name,double balance){
            this.accno=accno;
            this.name=name;
            this.balance=balance;
        }
        void deposit( double amount){
            balance=balance+amount;

        }
        void withdraw(double amount){
            balance=balance-amount;
        }
        void calculateInterest(){
            double interest  =balance *0.02;
            balance=balance+interest;
        }
        void displaydetails(){
            System.out.println("Account number="+accno);
            System.out.println("Name="+name);
            System.out.println("Balance="+balance);
        }
        public static void main(String[]args){
            Scanner sc=new Scanner(System.in);

            System.out.println("enter account number=");
            int accno=sc.nextInt();
            sc.nextLine();

            System.out.println("enter name=");
            String name=sc.nextLine();
           

            System.out.println("enter balance=");
            double balance=sc.nextDouble();

            Bankaccount b=new Bankaccount(accno, name, balance);

            System.out.println("enter deposit amount=");
            double deposit=sc.nextDouble();
            b.deposit(deposit);

            System.out.println("enter withdraw amount=");
            double withdraw=sc.nextDouble();
            b.withdraw(withdraw);

            b.calculateInterest();

            System.out.println("\n----Bankaccount details----");
            b.displaydetails();
            
        }
    
}
