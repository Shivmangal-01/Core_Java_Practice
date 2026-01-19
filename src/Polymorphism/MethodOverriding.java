package Polymorphism;
class PArent{
    void m1(){
        System.out.println("Parent class method");
    }
}
class Child extends PArent{
    void m2(){
        System.out.println("Child class method");
    }

    @Override
    void m1() {
        System.out.println("Child class method");
    }
}
public class MethodOverriding {
    public static void main(String[] args) {
        PArent p=new PArent();
        p.m1();

        Child c=new Child();
        c.m1();
        c.m2();
    }

}
