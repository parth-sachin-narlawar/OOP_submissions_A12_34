import java.util.*;
public class ScannerClassExample{
    public static void main(String[] args){
        String s ="Hello,This is Java";
        Scanner scan = new Scanner(s);
        System.out.println("Boolean Result: " +scan.hasNext());
        System.out.println("String: " +scan.nextLine());
        scan.close();
        System.out.println("----Enter your Details----");
        Scanner in = new Scanner(System.in);
        System.out.println("Enter you name: ");
        String name = in.next();
        System.out.println("Name: " +name);
        System.out.println("Enter your age: ");
        int i = in.nextInt();
        System.out.println("Age: " +i);
        System.out.println("Enter Salary: ");
        double d = in.nextDouble();
        System.out.println("Salary: " +d);
        in.close();
    }
}
