package InheritanceTask;
class A1{
    A1(){
        System.out.println("Constructor of A1");
    }
}
class B1 extends A1{
    B1(){
        System.out.println("Constructor of B1");
    }
}
class C1 extends B1{
    C1(){
        System.out.println("Constructor of C!");
    }
}
public class MultilevelInheritance3 {
    public static void main(String[] args) {
        C1 obj=new C1();

    }
}
