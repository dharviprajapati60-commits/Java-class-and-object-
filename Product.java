import java.util.Scanner;;
public class Product {
    int id,quentity;
    String name;
    double price;

    Product(int id, int quentity,String name,double price){
        this.id=id;
        this.quentity=quentity;
        this.price=price;
        this.name=name;
    }
    double calculatediscount(){
        return price*0.10;
    }
    double calculatestockvalue(){
        return price*quentity;
    }
    void displayProduct(){
        System.out.println("Id="+id);
        System.out.println("Name="+name);
        System.out.println("Quentity="+quentity);
        System.out.println("Price="+price);
        System.out.println("Stock="+calculatestockvalue());
        System.out.println("Disccount="+calculatediscount());
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter id=");
        int id=sc.nextInt();
        sc.nextLine();

        System.out.println("enter name=");
        String name=sc.nextLine();

        System.out.println("enter price=");
        double price=sc.nextDouble();

        System.out.println("enter quentity=");
        int quentity =sc.nextInt();

        Product p=new Product(id, quentity, name, price);

        System.out.println("\n ----Product details-----");
        p.displayProduct();
    }
    
}
