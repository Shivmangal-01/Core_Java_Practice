package Polymorphism.MethodOverloadingDemo;

public class StaticFinalPrivateMethodsCanBeOverloaded {
    static  void show(){
        System.out.println("Static show without parameter");
    }
    static  void show(String  s){
        System.out.println("Static show with string parameter");
    }
    private int sum(int a,int b){
        return a+b;
    }

    private  int sum(int a, int b,int c){
        return a+b+c;
    }
    final void m1(){
        System.out.println("Final method without parameter");
    }
    final void m1(String s){
        System.out.println("Final method with String parameter");
    }

    public static void main(String[] args) {
        StaticFinalPrivateMethodsCanBeOverloaded.show();
        StaticFinalPrivateMethodsCanBeOverloaded.show("Java");
        StaticFinalPrivateMethodsCanBeOverloaded obj=new StaticFinalPrivateMethodsCanBeOverloaded();
        System.out.println(obj.sum(1,2));
        System.out.println(obj.sum(1,2,2));
        obj.m1();
        obj.m1("Java");

    }
}
