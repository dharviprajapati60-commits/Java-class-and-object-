import java.util.Scanner;
public class Car {

    int id;
    int rentperday;
    String model;

    Car(int id, int rentperday, String model ){
        this.id=id;
        this.model=model;
        this.rentperday=rentperday;
    }
    double calculaterent(int day){
        return rentperday*day;
    }
    double applydiscount(double totalrent){
        double discount=totalrent*0.05;
        return totalrent-discount;
    }

    void displaybill(int day){
        double totalrent=calculaterent(day);
        double discount=applydiscount(totalrent);

        System.out.println("Car id="+id);
        System.out.println("Car model="+model);
        System.out.println("Rent per day="+rentperday);
        System.out.println("Days="+day);
        System.out.println("Totalrent="+totalrent);
        System.out.println("Disccount="+discount);

    }

    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);

        System.out.println("enter car id=");
        int id=sc.nextInt();
        sc.nextLine();

        System.out.println("enter car model=");
        String model=sc.nextLine();

        System.out.println("enter car rent=");
        int rentperday=sc.nextInt();

        System.out.println("enter number of day=");
        int day=sc.nextInt();

        Car c=new Car(id, rentperday, model);

        System.out.println("\n ------car details-----");
        c.displaybill(day);
    }
}
