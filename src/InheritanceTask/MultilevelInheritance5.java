package InheritanceTask;
class A3{
    boolean m1(){
        System.out.println("Method return type is boolean");
        return true;
    }

}
class B3 extends A3{
    int m2(){
        return 100;
    }
    double m3(){
        return 100.0;
    }
}
public class MultilevelInheritance5 extends B3 {
    public static void main(String[] args) {
        MultilevelInheritance5 obj=new MultilevelInheritance5();
        System.out.println(obj.m1());
        System.out.println(obj.m2());
        System.out.println(obj.m3());
    }
}
