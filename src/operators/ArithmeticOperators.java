package operators;

public class ArithmeticOperators {
    void meth1(){
        int a=50;
        int b=5;
        System.out.println("Addition : "+(a+b));//55
        System.out.println("Subtraction : "+(a-b));//45
        System.out.println("Multiplication : "+(a*b));//250
        System.out.println("Division : "+(a/b));//10
        System.out.println("Modulus : "+(55%5)); //5
    }

    public static void main(String[] args) {
        ArithmeticOperators obj=new ArithmeticOperators();
        obj.meth1();
    }
}
