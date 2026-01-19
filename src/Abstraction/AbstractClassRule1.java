package Abstraction;
abstract  class Parent{
    //rule-1 its not mandatory to have abstract  method in abstract class
    abstract void m1();
    abstract void m1(int a);

    //concrete method
    void show(){
        System.out.println("Abstract class method");
    }
}
public class AbstractClassRule1 extends Parent{
    @Override
    void m1() {
        System.out.println("method in abstract class without parameter");
    }

    @Override
    void m1(int a) {
        System.out.println("Method in abstract class with parameter int  : "+a);
    }

    public static void main(String[] args) {
        AbstractClassRule1 obj=new AbstractClassRule1();
        obj.m1();
        obj.m1(100);
        obj.show();

    }
}
