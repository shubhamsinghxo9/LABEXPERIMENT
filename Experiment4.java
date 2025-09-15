
import java.util.Scanner;

//Write a Java program that accepts three integers from the user and return true if 
//the second number is greater than first number and third number
// is greater than second number. If "abe" is true second number does not need to be greater than
class Experiment4{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        if(b>a && c>b) System.out.println(true);
        else System.out.println(false);

    }
}