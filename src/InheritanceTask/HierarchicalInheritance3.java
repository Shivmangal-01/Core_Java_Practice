package InheritanceTask;
class P{
    void m1(){
        System.out.println("PArent method");
    }
}
class C11 extends P{

}
class C22 extends P{

}
public class HierarchicalInheritance3 {
    public static void main(String[] args) {
        C22 obj=new C22();
        obj.m1();
        C11 obj2=new C11();
        obj2.m1();
    }
}
