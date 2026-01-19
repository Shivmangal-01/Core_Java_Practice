package Array;

public class SwappingTwoNumbers {
    public static void main(String[] args) {
        int a=10;
        int b=20;
        System.out.println(" Before Swapping");
        System.out.println("Value of a: "+a);
        System.out.println("Value of b: "+b);
        //swapping using third avariable
        int temp=a; //temp=10
        a=b;  //a=20
        b=temp;//b=10
        System.out.println(" After Swapping");
        System.out.println("Value of a: "+a);
        System.out.println("Value of b: "+b);
    }
}
