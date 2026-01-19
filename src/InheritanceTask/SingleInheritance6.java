package InheritanceTask;
class Parent4{
    void m1(){
        System.out.println("Parent - method without parameter");
    }
    void m2(String msg){
        System.out.println("Parent - method with parameter");
        System.out.println(msg);
    }
}
class Child4 extends Parent4{
    void m3(){
        System.out.println("Child -  method without parameter");
    }
}
public class SingleInheritance6 {
    public static void main(String[] args) {
        Child4 obj=new Child4();
        obj.m1();
        obj.m2("Hii");
        obj.m3();
    }

}
