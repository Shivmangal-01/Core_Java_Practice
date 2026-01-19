package InheritanceTask;
class Parent9{
    void m1(){
        System.out.println("Parent method");
    }
}
class Child9 extends Parent9{
    void m2(){
        System.out.println("Child method");
    }
}
class Child10 extends Parent9{

}
public class Hierarchical9 {
    public static void main(String[] args) {
        Child9 obj=new Child9();
        obj.m1();
        obj.m2();

        Child10 obj2=new Child10();
        obj2.m1();
    }
}
