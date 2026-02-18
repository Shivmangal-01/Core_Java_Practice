package Polymorphism.MethodOverloadingDemo;
abstract  class Demo{
    abstract  void sum(int a,int b);
    abstract  void sum(int a,int b, int c);
}
public class AbstractMethodCanBeOVerloaded  extends Demo{
    @Override
    void sum(int a, int b) {
        System.out.println("Sum : "+ (a+b));
    }

    @Override
    void sum(int a, int b, int c) {
        System.out.println("Sum : "+(a+b+c));
    }

    public static void main(String[] args) {
        AbstractMethodCanBeOVerloaded obj=new AbstractMethodCanBeOVerloaded();
        obj.sum(10,20);
        obj.sum(1,2,3);
    }
}
