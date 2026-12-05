//write a program to add three numbers
import java.util.Scanner;
public class Sum {
    public static void main(String[] args){
        int a = 64;
        int b = 57;
        int c = 92;
        System.out.println("The sum of three numbers are : ");
        int sum1 = a+b+c;
        System.out.println(sum1);
    }
}
//by taking user input
class UserInputSum{
    public static void main(String[] args){
      Scanner sc = new Scanner(System.in);
    System.out.println("Enter the 1st number");
      int a = sc.nextInt();
    System.out.println("Enter the 2nd number : ");
      int b = sc.nextInt();
    System.out.println("Enter the 3rd number: ");
      int c = sc.nextInt();
    double TotalSum = a+b+c;
    System.out.println("Sum of three numbers= " +TotalSum);
    sc.close();
    }

}
