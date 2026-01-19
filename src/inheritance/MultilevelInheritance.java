package inheritance;

public class MultilevelInheritance {
    public void m1(){
        System.out.println("Class MultilevelInheritance method");
    }
}
class x extends MultilevelInheritance{
    public void m2(){
        System.out.println("class x method");
    }
}
class Classy extends x{
    public void m3(){
        System.out.println("class y method");
    }

    public static void main(String[] args) {
        Classy y=new Classy();
        y.m1();
        y.m2();
        y.m3();
    }
}