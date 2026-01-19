package JavaBasics;

public class Calculator {
    void add(){
        int a=10;
        int b=20;
        System.out.println("Addition : "+(a+b) );
    }
    void sub(int a,int b){
        System.out.println("Subtraction : "+(a-b));
    }
    float multiply(int a,float b){
        System.out.println("Multiplication : ");
        return a*b;
    }
    int divide(){
        int num=10;
        int den=5;
        System.out.println("Division : ");
        return num/den;
    }

    public static void main(String[] args) {
        Calculator c=new Calculator();
        c.add();
        c.sub(100,50);
        float res=c.multiply(10,4.0f);
        System.out.println(res);
        int div=c.divide();
        System.out.println(div);

    }

}
