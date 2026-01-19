package InheritanceTask;
class Hybrid5GrandParent{
    void m1(){
        System.out.println("Grand parent method");
    }
}
class Hybrid5Parent extends Hybrid5GrandParent{

}
class Hybrid5Child1 extends Hybrid5Parent{
    void m3(){
        System.out.println("Child1 method");
    }
}
class Hybrid5Child2 extends Hybrid5Parent{
    void m2(){
        System.out.println("Child2 method");
    }
}
public class Hybrid5 {
    public static void main(String[] args) {
        Hybrid5Child1 obj=new Hybrid5Child1();
        obj.m3();
        obj.m1();
        Hybrid5Child2 obj2=new Hybrid5Child2();
        obj2.m1();
        obj2.m2();
    }
}
