package Polymorphism.MethodOverloadingDemo;

public class MethodOverloadingDemo {
    int  sum(int a){
        return a;
    }
    int sum(int a, int b){
        return  a+b;
    }
    int sum(int a,int b,int c){
        return  a+b+c;
    }
    public static void main(String[] args) {
        MethodOverloadingDemo obj=new MethodOverloadingDemo();
        System.out.println(obj.sum(10));
        System.out.println(obj.sum(10,20));
        System.out.println(obj.sum(10,20,30));
    }

}
