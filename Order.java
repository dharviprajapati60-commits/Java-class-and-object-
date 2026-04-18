import java.util.Scanner;
public class Order {

    int id;
    double price;

    Order(int id,double price){
        this.id=id;
        this.price=price;
    }
    double calculatetotal(){
        return price;
    }
    double applydisccount(){
        double disccount=price*0.10;
        return price-disccount;
    }
    void displayorder(){
        System.out.println("Id="+id);
        System.out.println("Price="+price);
        System.out.println("Disccount="+applydisccount());
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);

        System.out.println("enter id=");
        int id=sc.nextInt();

        System.out.println("enter price=");
        double price=sc.nextDouble();

        Order o=new Order(id, price);
        
        System.out.println("\n ----order details---");
        o.displayorder();
        o.calculatetotal();



    }
}
