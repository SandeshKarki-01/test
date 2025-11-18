import java.util.Scanner;
/**
 * Write a description of class Calculator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Calculator
{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in); //scanning import of java
        
        System.out.println("Enter the first number"); //Taking the first number
        int store= sc.nextInt();
        System.out.println("First Number is: "+store);
        
        
         System.out.println("Enter the second number"); //Taking the second number
        int store1= sc.nextInt();
        System.out.println( "Second Number is: "+store1);
        
        
    }
}