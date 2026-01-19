package InheritanceTask;
class XYZ{
    void m1(){
        System.out.println("Method without parameter");
    }
}
class XYZ1 extends XYZ{
    void m2(String msg){
        System.out.println("MEthod with string parameter : "+msg);
    }
}
class XYZ2 extends XYZ{
    void m3(int val){
        System.out.println("Method with int parameter");
    }

}
public class Hierarchical7 {
    public static void main(String[] args) {
        XYZ1 obj=new XYZ1();
        obj.m1();
        obj.m2("JAVA");

        XYZ2 obj2=new XYZ2();
        obj2.m1();
        obj2.m3(10);
    }
}
