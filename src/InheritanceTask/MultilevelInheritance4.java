package InheritanceTask;
class A2{
    void m1(){
        System.out.println("A2 method");
    }
    int m2(){
        return 100;
    }
}
class B2 extends A2{
    void m3(){
        System.out.println("B2 method");
    }
}
public class MultilevelInheritance4  extends B2{
    public static void main(String[] args) {
        MultilevelInheritance4 obj=new MultilevelInheritance4();
        obj.m1();
        System.out.println(obj.m2());
        obj.m3();
    }
}
