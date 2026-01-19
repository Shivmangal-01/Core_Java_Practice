package InheritanceTask;
class GrandParent5{
    GrandParent5(){
        System.out.println("GrandParent constructor");
    }
}
class Parent10 extends GrandParent5{
     Parent10(){
         System.out.println("Parent constructor");
     }
}
public class MultilevelInheritance10  extends Parent10{
    public static void main(String[] args) {
        MultilevelInheritance10 obj=new MultilevelInheritance10();

    }
}
