package InheritanceTask;
class GrandParent{
    void m1(){
        System.out.println("Grandparent method");
    }
}
class ParentA extends GrandParent{
    void m2(){
        System.out.println("Parent method");
    }
}
class ChildB extends ParentA{

}
public class MultilevelInheritance1 {
    public static void main(String[] args) {
        ChildB obj=new ChildB();
        obj.m1();
        obj.m2();
    }
}
