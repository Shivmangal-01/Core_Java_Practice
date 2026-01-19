package InheritanceTask;
class Parent5{
    void method1(){
        System.out.println("Parent method");
    }
}
class Child5 extends  Parent5{
    void m2(){
        System.out.println("Child method");
    }
}
public class SingleInheritance7 {
    public static void main(String[] args) {
        Child5 obj=new Child5();
        obj.method1();
        obj.m2();

    }
}
