package Array;

public class SwappingWithoutThirdVariable {
    public static void main(String[] args) {
        int a=10;
        int b=20;
        System.out.println(" Before Swapping");
        System.out.println("Value of a: "+a);
        System.out.println("Value of b: "+b);

        a=a+b;  //a=30
        b=a-b; //b=30-20=10
        a=a-b; //a=30-10=20
        System.out.println(" After Swapping");
        System.out.println("Value of a: "+a);
        System.out.println("Value of b: "+b);
    }
}
