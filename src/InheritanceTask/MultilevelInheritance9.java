package InheritanceTask;
class GrandParent4{

}
class ParentAA extends GrandParent4{
    void m1(){
        System.out.println("Parent method");
    }
}
class ChildCC extends ParentAA{
    void m2(){
        System.out.println("Child method");
    }
}
public class MultilevelInheritance9 {
    public static void main(String[] args) {
        ChildCC obj=new ChildCC();
        obj.m1();
        obj.m2();
    }
}
