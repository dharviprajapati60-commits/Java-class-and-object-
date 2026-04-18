import java.util.Scanner;
public class Student {
    String name;
    int rollno;
    double marks;

    Student(String name, int rollno,double marks){
        this.name=name;
        this.rollno=rollno;
        this.marks=marks;
    }
    
    double calculatepercentage(){
        return marks;
    }
    String calculateGrade(){
        if(marks>=80)
        {
            return "A";
        }
        else if(marks>=70)
        {
            return "B";

        }
        else if(marks>=60)
        {
            return "C";
        }
        else if(marks>=45)
        {
            return "D";
        }
        else 
        {
            return "F";
        }
    }
    void displayResult(){
        System.out.println(" name="+name);
        System.out.println("rollno="+rollno);
        System.out.println(" marks="+marks);
        System.out.println("Grade="+calculateGrade());
    
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter rollno=");
        int rollno=sc.nextInt();
        sc.nextLine();

        System.out.println("enter name=");
        String name=sc.nextLine();

        System.out.println("enter marks=");
        double marks=sc.nextDouble();

        Student s=new Student(name, rollno, marks);
       

        System.out.println("\n---student details-----");
        s.displayResult();
        
    }
}
