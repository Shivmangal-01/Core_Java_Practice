package JavaBasics;

public class MethodTest {
    void m1(){
        System.out.println("method without parameters");
    }
    char charReturn(){
        return 'A';
    }
    double m2(int a,long b){
        double res=a*b;
        return res;
    }
    public static void main(String[] args) {
        MethodTest obj=new MethodTest();
        double result=obj.m2(10,20);
        System.out.println(result);
    }
}
