package InheritanceTask;
class Parent{
    void m1(){
        System.out.println("Parent class method");
    }
}
class Child extends Parent{

}
public class SingleInheritance1 {
    public static void main(String[] args) {
        Child c=new Child();
        c.m1();
    }
}
