package InheritanceTask;
class ABC1{
    void m1(){
        System.out.println("ABC1 method");
    }
}
class ABC2 extends ABC1{
    void m2(){
        System.out.println("ABC2 method");
    }
}
class ABCChild1 extends ABC2{

}
class ABCChild2 extends ABC2{

}
public class Hybrid1 {
    public static void main(String[] args) {
        ABCChild1 obj=new ABCChild1();
        obj.m1();
        obj.m2();

        ABCChild2 obj2=new ABCChild2();
        obj2.m1();
        obj2.m2();
    }
}
