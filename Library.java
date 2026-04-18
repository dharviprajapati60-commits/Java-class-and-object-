import java.util.Scanner;
public class Library {

    int id;
    String title;
    String issuedate;
    boolean isReturn=false;

    Library(int id, String title,String issuedate){
        this.id=id;
        this.title=title;
        this.issuedate=issuedate;
    }
    
    void returnbook(){
        isReturn=true;
    }
    void calcultefine(int daylate){
        int fine=daylate*5;
        System.out.println("fine="+fine);
    }
    void displaydetails(){
        System.out.println("Id="+id);
        System.out.println("Title="+title);
        System.out.println("Issuedate="+issuedate);
        System.out.println("Returned="+isReturn );
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);

        System.out.println("enter book id=");
        int id=sc.nextInt();
        sc.nextLine();

        System.out.println("enter title=");
        String title=sc.nextLine();

        System.out.println("enter issue date=");
        String date=sc.nextLine();

        System.out.println("enter days late=");
        int days=sc.nextInt();

        Library l=new Library(id, title, date);
        l.returnbook();
        
        System.out.println("\n---- Library details----");
        l.displaydetails();
        l.calcultefine(days);
        
    }
}
