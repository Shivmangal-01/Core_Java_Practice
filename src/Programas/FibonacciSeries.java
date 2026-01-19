package Programas;
import java.util.Scanner;
public class FibonacciSeries {
    public static void main(String[] args) {
        int a=0;
        int b=1;
        int c;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter how many numbers series you want : ");
        int elements=sc.nextInt();

        System.out.print(a+" ");
        System.out.print(b+" ");

        for(int i=1;i<=elements;i++){
            c=a+b;
            System.out.print(c+" ");
            a=b;
            b=c;
        }
    }
}
