package InheritanceTask;
class A{
    void m1(){
        System.out.println("Class A method");
    }
}
class B extends A{
    void m2(){
        System.out.println("Class B method");
    }
}
public class SingleInheritance2 {
    public static void main(String[] args) {
        B b=new B();
        b.m2();//own method
        b.m1();//parent class method
    }
}
