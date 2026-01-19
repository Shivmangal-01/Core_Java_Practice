package Programas;
import java.util.Scanner;
public class NumberIsPRimeOrNot {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number : ");
        int num=sc.nextInt();

        //int num=7;
        int temp=0;
        for(int i=2;i<num-1;i++){
            if(num%i==0){
                temp+=1;
            }
        }
        if(temp==0){
            System.out.println(num+" Is  Prime number");
        }
        else{
            System.out.println(num+" Is not prime number");
        }

    }
}
