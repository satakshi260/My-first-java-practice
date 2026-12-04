import java.util.Scanner;             //Importing Scanner Class//
public class PercenatgeCalculator01 {
    public static void main(String[] args){
    System.out.println("total marks is 100");
    Scanner sc = new Scanner(System.in);
    System.out.println(" Enter the marks of 1st subject: ");
    int a = sc.nextInt();
    System.out.println("Enter the amrks of the 2nd subject: ");
    int b = sc.nextInt();
    System.out.println("Enter the marks of the 3rd subject");
    int c = sc.nextInt();
    System.out.println(" Enter the marks of the 4th subject: ");
    int d = sc.nextInt();
    System.out.println("Enter the marks of the 5th subject");
    int e = sc.nextInt();
    double percentage_calculation = (a+b+c+d+e)/5;
    System.out.println(" Your percenatge is : "+percentage_calculation);
    sc.close();

 }

    
}

    

