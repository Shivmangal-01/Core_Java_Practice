package InheritanceTask;
class AA3{

}
class BB3 extends AA3{
    void m1(){
        System.out.println("Child BB3 own method");
    }

}
class BB4 extends AA3{
    void m2(){
        System.out.println("Child BB4 own method");
    }
}
public class HierarchicalInheritance2 {
    public static void main(String[] args) {
        BB4 obj=new BB4();
        obj.m2();
        BB3 obj2=new BB3();
        obj2.m1();
    }
}
