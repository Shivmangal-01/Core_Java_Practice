package Constructor;
class A1{
    A1(){
        System.out.println("A1 class constructor");
    }
}
class B1 extends A1{
    B1(){
        System.out.println("B1 class constructor");
    }
}
class Child1 extends B1{
    Child1(){
        System.out.println("Child1 constructor");
    }
}
class Child2 extends B1{
    Child2(){
        System.out.println("Child2 constructor");
    }
}
public class ConstructorInHybridInheritance {
    public static void main(String[] args) {
        Child1 obj1=new Child1();
        System.out.println("======================================");
        Child2 obj2=new Child2();
    }
}
