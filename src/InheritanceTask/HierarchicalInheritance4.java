package InheritanceTask;
class P1{
    P1(){
        System.out.println("Parent constructor");
    }
}
class PC extends P1{
    PC(){
        System.out.println("PC constructor");
    }
}
class PC2 extends P1{

}
public class HierarchicalInheritance4 {
    public static void main(String[] args) {
        PC obj=new PC();
        PC2 obj2=new PC2();
    }

}
