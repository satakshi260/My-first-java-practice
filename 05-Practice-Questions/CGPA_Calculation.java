import java.util.Scanner;
public class CGPA_Calculation {
    public static void main(String[] args){
        float subject1 = 45;
        float subject2 = 95;
        float subject3 = 48;
        float cgpa = (subject1 + subject2 + subject3)/30;
        System.out.println(cgpa);
     }}

     //by taking user input
     class CGPA_userInput{
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the marks of 1st subject: ");
            float a = sc.nextFloat();
            System.out.println("Enter the 2nd number: ");
            float b = sc.nextFloat();
             System.out.println("Enter the 3nd number: ");
            float c = sc.nextFloat();
             System.out.println("CGPA of the student is : " +(a+b+c)/30);
             sc.close();
        } 
     }
