package JavaBasics;

public class Test {
    void m1(){
        System.out.println("Method without parameters");
    }
    int sum(int a,int b){
        System.out.println("method with two integers.");
        return a+b;
    }
    void name(String name){
        System.out.println("Method with String parameter");
        System.out.println("Name : "+ name);
    }
    int m2(){
        System.out.println("method without parameter with int return type");
        return 1;
    }
    public static void main(String[] args) {
        Test obj=new Test();
        obj.m1();
        obj.name("ABC");
        int res=obj.m2();
        System.out.println(res);
        int sumOfTwoNumbers=obj.sum(10,20);
    }
}
